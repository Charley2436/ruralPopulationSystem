// OperatorDao.java
package com.rural.population.dao;

import com.rural.population.entity.Operator;
import com.rural.population.util.MD5Util;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OperatorDao extends BaseDao {

    // 增加操作员
    public boolean addOperator(Operator operator) throws SQLException {
        // 加密密码
        String encryptedPassword = MD5Util.encrypt(operator.getPassword());

        String sql = "INSERT INTO operator (username, password, name, id_card, gender, " +
                "address, phone, email, work_region_id, is_admin) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        return executeUpdate(sql,
                operator.getUsername(),
                encryptedPassword,
                operator.getName(),
                operator.getIdCard(),
                operator.getGender(),
                operator.getAddress(),
                operator.getPhone(),
                operator.getEmail(),
                operator.getWorkRegionId(),
                operator.getIsAdmin()
        ) > 0;
    }

    // 删除操作员
    public boolean deleteOperator(int id) throws SQLException {
        // 检查是否是管理员
        Operator operator = getOperatorById(id);
        if (operator != null && operator.isAdmin()) {
            // 检查是否还有其他管理员
            String checkSql = "SELECT COUNT(*) FROM operator WHERE is_admin = true AND id != ?";
            try (ResultSet rs = executeQuery(checkSql, id)) {
                if (rs.next() && rs.getInt(1) == 0) {
                    throw new SQLException("不能删除唯一的管理员账号");
                }
            }
        }

        // 检查是否有户头与此操作员关联
        String checkSql = "SELECT COUNT(*) FROM household WHERE operator_id = ?";
        try (ResultSet rs = executeQuery(checkSql, id)) {
            if (rs.next() && rs.getInt(1) > 0) {
                throw new SQLException("该操作员有关联的户头，无法删除");
            }
        }

        String sql = "DELETE FROM operator WHERE id = ?";
        return executeUpdate(sql, id) > 0;
    }

    // 修改操作员
    public boolean updateOperator(Operator operator) throws SQLException {
        // 检查是否需要更新密码
        Operator oldOperator = getOperatorById(operator.getId());
        String password = operator.getPassword();

        // 如果密码为空或与旧密码相同，则不更新密码
        if (password == null || password.isEmpty() ||
                password.equals(oldOperator.getPassword())) {
            String sql = "UPDATE operator SET username = ?, name = ?, id_card = ?, " +
                    "gender = ?, address = ?, phone = ?, email = ?, " +
                    "work_region_id = ?, is_admin = ? WHERE id = ?";

            return executeUpdate(sql,
                    operator.getUsername(),
                    operator.getName(),
                    operator.getIdCard(),
                    operator.getGender(),
                    operator.getAddress(),
                    operator.getPhone(),
                    operator.getEmail(),
                    operator.getWorkRegionId(),
                    operator.getIsAdmin(),
                    operator.getId()
            ) > 0;
        } else {
            // 更新密码
            String encryptedPassword = MD5Util.encrypt(password);

            String sql = "UPDATE operator SET username = ?, password = ?, name = ?, " +
                    "id_card = ?, gender = ?, address = ?, phone = ?, email = ?, " +
                    "work_region_id = ?, is_admin = ? WHERE id = ?";

            return executeUpdate(sql,
                    operator.getUsername(),
                    encryptedPassword,
                    operator.getName(),
                    operator.getIdCard(),
                    operator.getGender(),
                    operator.getAddress(),
                    operator.getPhone(),
                    operator.getEmail(),
                    operator.getWorkRegionId(),
                    operator.getIsAdmin(),
                    operator.getId()
            ) > 0;
        }
    }

    // 查询所有操作员
    public List<Operator> getAllOperators() throws SQLException {
        List<Operator> list = new ArrayList<>();
        String sql = "SELECT o.*, r.region_name FROM operator o " +
                "LEFT JOIN region r ON o.work_region_id = r.id " +
                "ORDER BY o.is_admin DESC, o.created_time DESC";

        try (ResultSet rs = executeQuery(sql)) {
            while (rs.next()) {
                list.add(extractOperatorFromResultSet(rs));
            }
        }
        return list;
    }

    // 根据ID查询操作员
    public Operator getOperatorById(int id) throws SQLException {
        String sql = "SELECT o.*, r.region_name FROM operator o " +
                "LEFT JOIN region r ON o.work_region_id = r.id " +
                "WHERE o.id = ?";

        try (ResultSet rs = executeQuery(sql, id)) {
            if (rs.next()) {
                return extractOperatorFromResultSet(rs);
            }
        }
        return null;
    }

    // 根据用户名查询操作员
    public Operator getOperatorByUsername(String username) throws SQLException {
        String sql = "SELECT o.*, r.region_name FROM operator o " +
                "LEFT JOIN region r ON o.work_region_id = r.id " +
                "WHERE o.username = ?";

        try (ResultSet rs = executeQuery(sql, username)) {
            if (rs.next()) {
                return extractOperatorFromResultSet(rs);
            }
        }
        return null;
    }

    // 验证登录
    public Operator validateLogin(String username, String password) throws SQLException {
        Operator operator = getOperatorByUsername(username);
        if (operator != null) {
            // 验证密码
            if (MD5Util.verify(password, operator.getPassword())) {
                return operator;
            }
        }
        return null;
    }
    // 方法2：新增一个专门验证密码的方法（推荐）
    public boolean checkPassword(int operatorId, String password) throws SQLException {
        String sql = "SELECT password FROM operator WHERE id = ?";
        try (ResultSet rs = executeQuery(sql, operatorId)) {
            if (rs.next()) {
                String storedPassword = rs.getString("password");
                return MD5Util.verify(password, storedPassword);
            }
        }
        return false;
    }

    // 修改密码
    public boolean changePassword(int operatorId, String newPassword) throws SQLException {
        String encryptedPassword = MD5Util.encrypt(newPassword);
        String sql = "UPDATE operator SET password = ? WHERE id = ?";
        return executeUpdate(sql, encryptedPassword, operatorId) > 0;
    }

    // 检查用户名是否存在
    public boolean existsUsername(String username) throws SQLException {
        return exists("operator", "username", username);
    }

    // 检查身份证号是否存在
    public boolean existsIdCard(String idCard) throws SQLException {
        return exists("operator", "id_card", idCard);
    }

    // 从结果集提取操作员对象
    private Operator extractOperatorFromResultSet(ResultSet rs) throws SQLException {
        Operator operator = new Operator();
        operator.setId(rs.getInt("id"));
        operator.setUsername(rs.getString("username"));
        operator.setPassword(rs.getString("password"));
        operator.setName(rs.getString("name"));
        operator.setIdCard(rs.getString("id_card"));
        operator.setGender(rs.getString("gender"));
        operator.setAddress(rs.getString("address"));
        operator.setPhone(rs.getString("phone"));
        operator.setEmail(rs.getString("email"));
        operator.setWorkRegionId(rs.getInt("work_region_id"));
        operator.setIsAdmin(rs.getBoolean("is_admin"));
        operator.setCreatedTime(rs.getTimestamp("created_time"));

        // 关联的地区名称
        operator.setWorkRegionName(rs.getString("region_name"));

        return operator;
    }

    // 获取操作员数量
    public int getOperatorCount() throws SQLException {
        return getTotalCount("operator");
    }

    // 获取管理员数量
    public int getAdminCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM operator WHERE is_admin = true";
        try (ResultSet rs = executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
}