// HouseholdDao.java
package com.rural.population.dao;

import com.rural.population.entity.Household;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HouseholdDao extends BaseDao {

    // 增加户头
    public boolean addHousehold(Household household) throws SQLException {
        String sql = "INSERT INTO household (householder_name, id_card, gender, address, " +
                "house_area, phone, family_size, poverty_type_id, region_id, operator_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        return executeUpdate(sql,
                household.getHouseholderName(),
                household.getIdCard(),
                household.getGender(),
                household.getAddress(),
                household.getHouseArea(),
                household.getPhone(),
                household.getFamilySize(),
                household.getPovertyTypeId(),
                household.getRegionId(),
                household.getOperatorId()
        ) > 0;
    }

    // 删除户头
    public boolean deleteHousehold(int id) throws SQLException {
        String sql = "DELETE FROM household WHERE id = ?";
        return executeUpdate(sql, id) > 0;
    }

    // 修改户头
    public boolean updateHousehold(Household household) throws SQLException {
        String sql = "UPDATE household SET householder_name = ?, id_card = ?, gender = ?, " +
                "address = ?, house_area = ?, phone = ?, family_size = ?, " +
                "poverty_type_id = ?, region_id = ? WHERE id = ?";

        return executeUpdate(sql,
                household.getHouseholderName(),
                household.getIdCard(),
                household.getGender(),
                household.getAddress(),
                household.getHouseArea(),
                household.getPhone(),
                household.getFamilySize(),
                household.getPovertyTypeId(),
                household.getRegionId(),
                household.getId()
        ) > 0;
    }

    // 查询所有户头
    public List<Household> getAllHouseholds() throws SQLException {
        List<Household> list = new ArrayList<>();
        String sql = "SELECT h.*, p.type_name as poverty_type_name, " +
                "r.region_name, o.name as operator_name " +
                "FROM household h " +
                "LEFT JOIN poverty_type p ON h.poverty_type_id = p.id " +
                "LEFT JOIN region r ON h.region_id = r.id " +
                "LEFT JOIN operator o ON h.operator_id = o.id " +
                "ORDER BY h.created_time DESC";

        try (ResultSet rs = executeQuery(sql)) {
            while (rs.next()) {
                list.add(extractHouseholdFromResultSet(rs));
            }
        }
        return list;
    }

    // 根据ID查询户头
    public Household getHouseholdById(int id) throws SQLException {
        String sql = "SELECT h.*, p.type_name as poverty_type_name, " +
                "r.region_name, o.name as operator_name " +
                "FROM household h " +
                "LEFT JOIN poverty_type p ON h.poverty_type_id = p.id " +
                "LEFT JOIN region r ON h.region_id = r.id " +
                "LEFT JOIN operator o ON h.operator_id = o.id " +
                "WHERE h.id = ?";

        try (ResultSet rs = executeQuery(sql, id)) {
            if (rs.next()) {
                return extractHouseholdFromResultSet(rs);
            }
        }
        return null;
    }

    // 根据操作员ID查询户头
    public List<Household> getHouseholdsByOperatorId(int operatorId) throws SQLException {
        List<Household> list = new ArrayList<>();
        String sql = "SELECT h.*, p.type_name as poverty_type_name, " +
                "r.region_name, o.name as operator_name " +
                "FROM household h " +
                "LEFT JOIN poverty_type p ON h.poverty_type_id = p.id " +
                "LEFT JOIN region r ON h.region_id = r.id " +
                "LEFT JOIN operator o ON h.operator_id = o.id " +
                "WHERE h.operator_id = ? " +
                "ORDER BY h.created_time DESC";

        try (ResultSet rs = executeQuery(sql, operatorId)) {
            while (rs.next()) {
                list.add(extractHouseholdFromResultSet(rs));
            }
        }
        return list;
    }

    // 根据地区ID查询户头
    public List<Household> getHouseholdsByRegionId(int regionId) throws SQLException {
        List<Household> list = new ArrayList<>();
        String sql = "SELECT h.*, p.type_name as poverty_type_name, " +
                "r.region_name, o.name as operator_name " +
                "FROM household h " +
                "LEFT JOIN poverty_type p ON h.poverty_type_id = p.id " +
                "LEFT JOIN region r ON h.region_id = r.id " +
                "LEFT JOIN operator o ON h.operator_id = o.id " +
                "WHERE h.region_id = ? " +
                "ORDER BY h.created_time DESC";

        try (ResultSet rs = executeQuery(sql, regionId)) {
            while (rs.next()) {
                list.add(extractHouseholdFromResultSet(rs));
            }
        }
        return list;
    }

    // 根据贫困类型查询户头
    public List<Household> getHouseholdsByPovertyType(int povertyTypeId) throws SQLException {
        List<Household> list = new ArrayList<>();
        String sql = "SELECT h.*, p.type_name as poverty_type_name, " +
                "r.region_name, o.name as operator_name " +
                "FROM household h " +
                "LEFT JOIN poverty_type p ON h.poverty_type_id = p.id " +
                "LEFT JOIN region r ON h.region_id = r.id " +
                "LEFT JOIN operator o ON h.operator_id = o.id " +
                "WHERE h.poverty_type_id = ? " +
                "ORDER BY h.created_time DESC";

        try (ResultSet rs = executeQuery(sql, povertyTypeId)) {
            while (rs.next()) {
                list.add(extractHouseholdFromResultSet(rs));
            }
        }
        return list;
    }

    // 搜索户头（按户主名或身份证）
    public List<Household> searchHouseholds(String keyword) throws SQLException {
        List<Household> list = new ArrayList<>();
        String sql = "SELECT h.*, p.type_name as poverty_type_name, " +
                "r.region_name, o.name as operator_name " +
                "FROM household h " +
                "LEFT JOIN poverty_type p ON h.poverty_type_id = p.id " +
                "LEFT JOIN region r ON h.region_id = r.id " +
                "LEFT JOIN operator o ON h.operator_id = o.id " +
                "WHERE h.householder_name LIKE ? OR h.id_card LIKE ? " +
                "ORDER BY h.created_time DESC";

        String likeKeyword = "%" + keyword + "%";
        try (ResultSet rs = executeQuery(sql, likeKeyword, likeKeyword)) {
            while (rs.next()) {
                list.add(extractHouseholdFromResultSet(rs));
            }
        }
        return list;
    }

    // 检查身份证号是否存在
    public boolean existsIdCard(String idCard) throws SQLException {
        return exists("household", "id_card", idCard);
    }

    // 更新家庭人口数量
    public boolean updateFamilySize(int householdId, int newSize) throws SQLException {
        String sql = "UPDATE household SET family_size = ? WHERE id = ?";
        return executeUpdate(sql, newSize, householdId) > 0;
    }

    // 从结果集提取户头对象
    private Household extractHouseholdFromResultSet(ResultSet rs) throws SQLException {
        Household household = new Household();
        household.setId(rs.getInt("id"));
        household.setHouseholderName(rs.getString("householder_name"));
        household.setIdCard(rs.getString("id_card"));
        household.setGender(rs.getString("gender"));
        household.setAddress(rs.getString("address"));
        household.setHouseArea(rs.getDouble("house_area"));
        household.setPhone(rs.getString("phone"));
        household.setFamilySize(rs.getInt("family_size"));
        household.setPovertyTypeId(rs.getInt("poverty_type_id"));
        household.setRegionId(rs.getInt("region_id"));
        household.setOperatorId(rs.getInt("operator_id"));
        household.setCreatedTime(rs.getTimestamp("created_time"));

        // 关联信息
        household.setPovertyTypeName(rs.getString("poverty_type_name"));
        household.setRegionName(rs.getString("region_name"));
        household.setOperatorName(rs.getString("operator_name"));

        return household;
    }

    // 获取户头数量
    public int getHouseholdCount() throws SQLException {
        return getTotalCount("household");
    }

    // 获取各类贫困家庭统计
    public List<Object[]> getPovertyStatistics() throws SQLException {
        List<Object[]> statistics = new ArrayList<>();
        String sql = "SELECT p.type_name, COUNT(h.id) as count " +
                "FROM poverty_type p " +
                "LEFT JOIN household h ON p.id = h.poverty_type_id " +
                "GROUP BY p.id, p.type_name " +
                "ORDER BY count DESC";

        try (ResultSet rs = executeQuery(sql)) {
            while (rs.next()) {
                Object[] stat = new Object[2];
                stat[0] = rs.getString("type_name");
                stat[1] = rs.getInt("count");
                statistics.add(stat);
            }
        }
        return statistics;
    }
}