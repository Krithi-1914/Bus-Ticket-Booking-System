package com.wipro.bus.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getDBConnection() {

        Connection con = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "KRITHIKAA",      // change if needed
                    "system"     // change your password
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
