package db;

import java.sql.*;

public class DBConnection {

    private static Connection con;

    public static Connection getConnection() {

        try {

            if (con == null || con.isClosed()) {

                Class.forName("oracle.jdbc.driver.OracleDriver");

                con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:XE",
                        "smartcampus",
                        "smartcampus");

                System.out.println("Database Connected Successfully");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

}