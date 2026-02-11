package com.wipro.book.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBUtil {
	    public static Connection getDBConnection() {
	        try {
	            Class.forName("oracle.jdbc.driver.OracleDriver");
	            String url = "jdbc:oracle:thin:@localhost:1521/XE";
	            String user = "haripriya";
	            String pass = "pass123";
	            return DriverManager.getConnection(url, user, pass);
	        } catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        }
	        return null;
	    }
	}


