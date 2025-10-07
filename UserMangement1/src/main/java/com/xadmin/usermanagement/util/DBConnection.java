package com.xadmin.usermanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static String jdbcURL = "jdbc:mysql://localhost:3306/yourdbname?useSSL=false";
    private static String jdbcUsername = "root";        // change if needed
    private static String jdbcPassword = "root";    // change if needed

    public static  Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/userdb";
        String username = "root";
        String password = "root";

        Connection conn = DriverManager.getConnection(url, username, password);
        return conn;
    }

}
