package com.proj.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataSource {

    private static final String URl = "jdbc:mysql://localhost:3306/proj";
    private static final String USER = "root";
    private static final String PASSWORD = "2009";

    private static Connection connection;

    public static Connection getConnection(){


        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URl, USER, PASSWORD);
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return connection;
    }
}

