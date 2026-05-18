package com.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class Task2 {
	public static void insert() {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/ajay","root","kalyani@2004");
		PreparedStatement pt=con.prepareStatement("insert into student values(?,?,?)");
		pt.setInt(1, 222);
		pt.setString(2, "vicky");
		pt.setInt(3, 300);
		int n=pt.executeUpdate();
		if(n>0)
		System.out.println("1 row affected");
		
	}
	
	catch(Exception e) {
		System.out.println(e);
	}
	}
	public static void select() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/ajay","root","kalyani@2004");
			PreparedStatement pt=con.prepareStatement("select * from student");
			ResultSet rs= pt.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3));
			}
			
		}
		
		catch(Exception e) {
			System.out.println(e);
		}
		}
	




	public static void main(String[] args) {
		Task2 t=new Task2();
		t.insert();
		t.select();
		
				

	}

}

