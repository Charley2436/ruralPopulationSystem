// FamilyMemberDao.java
package com.rural.population.dao;

import com.rural.population.entity.FamilyMember;
import com.rural.population.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FamilyMemberDao extends BaseDao {

    // 增加家庭成员
    public boolean addFamilyMember(FamilyMember member) throws SQLException {
        String sql = "INSERT INTO family_member (household_id, name, id_card, gender, " +
                "address, phone, work_unit, relation_to_householder) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseUtil.getConnection();
            DatabaseUtil.beginTransaction(conn);

            // 插入家庭成员
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, member.getHouseholdId());
            pstmt.setString(2, member.getName());
            pstmt.setString(3, member.getIdCard());
            pstmt.setString(4, member.getGender());
            pstmt.setString(5, member.getAddress());
            pstmt.setString(6, member.getPhone());
            pstmt.setString(7, member.getWorkUnit());
            pstmt.setString(8, member.getRelationToHouseholder());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                // 更新户头的家庭人口数量
                updateHouseholdFamilySize(conn, member.getHouseholdId(), 1);

                DatabaseUtil.commitTransaction(conn);
                return true;
            }

            return false;
        } catch (SQLException e) {
            DatabaseUtil.rollbackTransaction(conn);
            throw e;
        } finally {
            DatabaseUtil.close(conn, pstmt, null);
        }
    }

    // 删除家庭成员
    public boolean deleteFamilyMember(int id) throws SQLException {
        // 先获取家庭成员信息
        FamilyMember member = getFamilyMemberById(id);
        if (member == null) {
            return false;
        }

        String sql = "DELETE FROM family_member WHERE id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseUtil.getConnection();
            DatabaseUtil.beginTransaction(conn);

            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                // 更新户头的家庭人口数量
                updateHouseholdFamilySize(conn, member.getHouseholdId(), -1);

                DatabaseUtil.commitTransaction(conn);
                return true;
            }

            return false;
        } catch (SQLException e) {
            DatabaseUtil.rollbackTransaction(conn);
            throw e;
        } finally {
            DatabaseUtil.close(conn, pstmt, null);
        }
    }

    // 修改家庭成员
    public boolean updateFamilyMember(FamilyMember member) throws SQLException {
        String sql = "UPDATE family_member SET name = ?, id_card = ?, gender = ?, " +
                "address = ?, phone = ?, work_unit = ?, relation_to_householder = ? " +
                "WHERE id = ?";

        return executeUpdate(sql,
                member.getName(),
                member.getIdCard(),
                member.getGender(),
                member.getAddress(),
                member.getPhone(),
                member.getWorkUnit(),
                member.getRelationToHouseholder(),
                member.getId()
        ) > 0;
    }

    // 查询所有家庭成员
    public List<FamilyMember> getAllFamilyMembers() throws SQLException {
        List<FamilyMember> list = new ArrayList<>();
        String sql = "SELECT fm.*, h.householder_name FROM family_member fm " +
                "LEFT JOIN household h ON fm.household_id = h.id " +
                "ORDER BY fm.created_time DESC";

        try (ResultSet rs = executeQuery(sql)) {
            while (rs.next()) {
                list.add(extractFamilyMemberFromResultSet(rs));
            }
        }
        return list;
    }

    // 根据ID查询家庭成员
    public FamilyMember getFamilyMemberById(int id) throws SQLException {
        String sql = "SELECT fm.*, h.householder_name FROM family_member fm " +
                "LEFT JOIN household h ON fm.household_id = h.id " +
                "WHERE fm.id = ?";

        try (ResultSet rs = executeQuery(sql, id)) {
            if (rs.next()) {
                return extractFamilyMemberFromResultSet(rs);
            }
        }
        return null;
    }

    // 根据户头ID查询家庭成员
    public List<FamilyMember> getFamilyMembersByHouseholdId(int householdId) throws SQLException {
        List<FamilyMember> list = new ArrayList<>();
        String sql = "SELECT fm.*, h.householder_name FROM family_member fm " +
                "LEFT JOIN household h ON fm.household_id = h.id " +
                "WHERE fm.household_id = ? " +
                "ORDER BY fm.relation_to_householder, fm.created_time";

        try (ResultSet rs = executeQuery(sql, householdId)) {
            while (rs.next()) {
                list.add(extractFamilyMemberFromResultSet(rs));
            }
        }
        return list;
    }

    // 搜索家庭成员
    public List<FamilyMember> searchFamilyMembers(String keyword) throws SQLException {
        List<FamilyMember> list = new ArrayList<>();
        String sql = "SELECT fm.*, h.householder_name FROM family_member fm " +
                "LEFT JOIN household h ON fm.household_id = h.id " +
                "WHERE fm.name LIKE ? OR fm.id_card LIKE ? " +
                "ORDER BY fm.created_time DESC";

        String likeKeyword = "%" + keyword + "%";
        try (ResultSet rs = executeQuery(sql, likeKeyword, likeKeyword)) {
            while (rs.next()) {
                list.add(extractFamilyMemberFromResultSet(rs));
            }
        }
        return list;
    }

    // 检查身份证号是否存在
    public boolean existsIdCard(String idCard) throws SQLException {
        return exists("family_member", "id_card", idCard);
    }

    // 更新户头家庭人口数量（内部方法）
    private void updateHouseholdFamilySize(Connection conn, int householdId, int change) throws SQLException {
        // 获取当前家庭人口
        String sql = "SELECT family_size FROM household WHERE id = ?";
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, householdId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                int currentSize = rs.getInt("family_size");
                int newSize = currentSize + change;

                // 更新
                sql = "UPDATE household SET family_size = ? WHERE id = ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, newSize);
                pstmt.setInt(2, householdId);
                pstmt.executeUpdate();
            }
        } finally {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
        }
    }

    // 从结果集提取家庭成员对象
    private FamilyMember extractFamilyMemberFromResultSet(ResultSet rs) throws SQLException {
        FamilyMember member = new FamilyMember();
        member.setId(rs.getInt("id"));
        member.setHouseholdId(rs.getInt("household_id"));
        member.setName(rs.getString("name"));
        member.setIdCard(rs.getString("id_card"));
        member.setGender(rs.getString("gender"));
        member.setAddress(rs.getString("address"));
        member.setPhone(rs.getString("phone"));
        member.setWorkUnit(rs.getString("work_unit"));
        member.setRelationToHouseholder(rs.getString("relation_to_householder"));
        member.setCreatedTime(rs.getTimestamp("created_time"));

        // 关联信息
        member.setHouseholderName(rs.getString("householder_name"));

        return member;
    }

    // 获取家庭成员数量
    public int getFamilyMemberCount() throws SQLException {
        return getTotalCount("family_member");
    }

    // 根据户头ID获取家庭成员数量
    public int getFamilyMemberCountByHousehold(int householdId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM family_member WHERE household_id = ?";
        try (ResultSet rs = executeQuery(sql, householdId)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
}