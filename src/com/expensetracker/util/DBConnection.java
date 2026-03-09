package com.expensetracker.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection conn = null;

        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/expense_tracker",
                    "root",
                    "Jeno@2429"
            );



        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}