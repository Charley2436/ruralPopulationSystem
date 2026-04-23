// PovertyTypeDao.java
package com.rural.population.dao;

import com.rural.population.entity.PovertyType;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PovertyTypeDao extends BaseDao {

    // 增加贫困种类
    public boolean addPovertyType(PovertyType povertyType) throws SQLException {
        String sql = "INSERT INTO poverty_type (type_name, description) VALUES (?, ?)";
        return executeUpdate(sql, povertyType.getTypeName(), povertyType.getDescription()) > 0;
    }

    // 删除贫困种类
    public boolean deletePovertyType(int id) throws SQLException {
        // 检查是否有户头使用此贫困类型
        String checkSql = "SELECT COUNT(*) FROM household WHERE poverty_type_id = ?";
        try (ResultSet rs = executeQuery(checkSql, id)) {
            if (rs.next() && rs.getInt(1) > 0) {
                throw new SQLException("该贫困类型已被使用，无法删除");
            }
        }

        String sql = "DELETE FROM poverty_type WHERE id = ?";
        return executeUpdate(sql, id) > 0;
    }

    // 修改贫困种类
    public boolean updatePovertyType(PovertyType povertyType) throws SQLException {
        String sql = "UPDATE poverty_type SET type_name = ?, description = ? WHERE id = ?";
        return executeUpdate(sql, povertyType.getTypeName(),
                povertyType.getDescription(), povertyType.getId()) > 0;
    }

    // 查询所有贫困种类
    public List<PovertyType> getAllPovertyTypes() throws SQLException {
        List<PovertyType> list = new ArrayList<>();
        String sql = "SELECT * FROM poverty_type ORDER BY created_time DESC";

        try (ResultSet rs = executeQuery(sql)) {
            while (rs.next()) {
                list.add(extractPovertyTypeFromResultSet(rs));
            }
        }
        return list;
    }

    // 根据ID查询贫困种类
    public PovertyType getPovertyTypeById(int id) throws SQLException {
        String sql = "SELECT * FROM poverty_type WHERE id = ?";

        try (ResultSet rs = executeQuery(sql, id)) {
            if (rs.next()) {
                return extractPovertyTypeFromResultSet(rs);
            }
        }
        return null;
    }

    // 根据名称查询贫困种类
    public PovertyType getPovertyTypeByName(String name) throws SQLException {
        String sql = "SELECT * FROM poverty_type WHERE type_name = ?";

        try (ResultSet rs = executeQuery(sql, name)) {
            if (rs.next()) {
                return extractPovertyTypeFromResultSet(rs);
            }
        }
        return null;
    }

    // 从结果集提取贫困种类对象
    private PovertyType extractPovertyTypeFromResultSet(ResultSet rs) throws SQLException {
        PovertyType povertyType = new PovertyType();
        povertyType.setId(rs.getInt("id"));
        povertyType.setTypeName(rs.getString("type_name"));
        povertyType.setDescription(rs.getString("description"));
        povertyType.setCreatedTime(rs.getTimestamp("created_time"));
        return povertyType;
    }

    // 获取贫困种类数量
    public int getPovertyTypeCount() throws SQLException {
        return getTotalCount("poverty_type");
    }
}