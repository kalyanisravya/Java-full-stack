package com.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Task1 {

	public static void main(String[] args) {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/ajay","root","kalyani@2004");
		PreparedStatement pt=con.prepareStatement("insert into student values(?,?,?)");
		pt.setInt(1,111);
		pt.setString(2,"deepu");
		pt.setInt(3,1000);
		pt.executeUpdate();
		System.out.println("ok");
		
		
	}
	catch(Exception e) {
		System.out.println(e);
	}

	}

}
