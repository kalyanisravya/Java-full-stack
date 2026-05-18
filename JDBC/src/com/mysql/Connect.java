package com.mysql;


import java.sql.Connection;
import java.sql.DriverManager;

public class Connect {
	private static final String Url="jdbc:mysql://localhost:3306/ajay";
	private static final String name="root";
	private static final String password="kalyani@2004";
	public static Connection getConnection() {
	Connection con=null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection(Url,name,password);
		
		
		
	}catch(Exception e) {
		System.out.println(e);
	}
	return con;
	}
}
