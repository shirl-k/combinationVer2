package com.example.combinationVer2.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbc {
    public static void main(String[] args) {
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1:3306/combweb_db",
                    "sehee",
                    "0musroze!");
            System.out.println("연결 성공");

        }catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try{
                    conn.close();
                    System.out.println("연결 끊기");
                } catch (SQLException e) {}
             }
        }
    }
}
