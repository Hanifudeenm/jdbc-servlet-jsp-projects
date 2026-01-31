package com.jsp.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    // Database details
    static String url = "jdbc:postgresql://localhost:5432/mydb";
    static String user = "postgres";
    static String password = "8870";

    public static Connection getConnection() {

        Connection con = null;

        try {
            // Load driver
            Class.forName("org.postgresql.Driver");

            // Create connection
            con = DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
