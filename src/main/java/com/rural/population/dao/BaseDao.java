// BaseDao.java
package com.rural.population.dao;

import com.rural.population.util.DatabaseUtil;
import java.sql.*;

public abstract class BaseDao {

    // 执行更新操作
    protected int executeUpdate(String sql, Object... params) throws SQLException {
        return DatabaseUtil.executeUpdate(sql, params);
    }

    // 执行查询操作
    protected ResultSet executeQuery(String sql, Object... params) throws SQLException {
        return DatabaseUtil.executeQuery(sql, params);
    }

    // 获取总记录数
    protected int getTotalCount(String tableName) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + tableName;
        try (ResultSet rs = executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    // 检查记录是否存在
    protected boolean exists(String tableName, String column, Object value) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + tableName + " WHERE " + column + " = ?";
        try (ResultSet rs = executeQuery(sql, value)) {
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        }
        return false;
    }
}