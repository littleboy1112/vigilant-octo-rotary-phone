package com.liuzeyu.jobtracker.util;

import java.sql.*;

public class DBUtil {
    private static final String JDBC_DRIVER = "org.sqlite.JDBC";
    private static final String DB_URL = "jdbc:sqlite:jobs.db";

    // 注册驱动
    static {
        try {
            Class.forName(JDBC_DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // 获取数据库连接
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    // 关闭资源
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 初始化数据库
    public static void initDatabase() {
        Connection conn = null;
        Statement stmt = null;
        try {
            conn = getConnection();
            stmt = conn.createStatement();
            
            // 创建jobs表
            String sql = "CREATE TABLE IF NOT EXISTS jobs (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "company_name TEXT NOT NULL, " +
                    "job_name TEXT NOT NULL, " +
                    "salary TEXT, " +
                    "requirements TEXT, " +
                    "location TEXT, " +
                    "post_date TEXT, " +
                    "status TEXT)";
            stmt.executeUpdate(sql);
            
            System.out.println("数据库初始化成功");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(conn, stmt, null);
        }
    }
}