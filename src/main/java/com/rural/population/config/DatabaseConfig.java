// DatabaseConfig.java
package com.rural.population.config;

import com.rural.population.util.MD5Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    public static final String URL = "jdbc:mysql://localhost:3306/rps?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
    public static final String USER = "root";
    public static final String PASSWORD = "1234"; // 请修改为您的数据库密码
    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    // 可选：连接池配置
    public static final int INITIAL_POOL_SIZE = 5;
    public static final int MAX_POOL_SIZE = 20;
    public static final int MIN_POOL_SIZE = 3;
    public static final int MAX_IDLE_TIME = 30000;

    /*public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("数据库连接成功！");
        } catch (SQLException e) {
            System.out.println("连接失败原因：" + e.getMessage());
        }
    }*/

    // 在MD5Util里写个main方法
    public static void main(String[] args) {
        System.out.println(MD5Util.encrypt("123456"));
    }
}