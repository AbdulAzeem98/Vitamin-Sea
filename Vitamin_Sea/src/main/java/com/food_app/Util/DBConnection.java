 package com.food_app.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static String URL = "jdbc:mysql://localhost:3306/food_delivery_project";
	private static String USERNAME = "root";
	private static String PASSWORD ="Azeem$19";
	private static Connection connection;
	
	public static Connection getConnection(){
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return connection;
	}

	
}
