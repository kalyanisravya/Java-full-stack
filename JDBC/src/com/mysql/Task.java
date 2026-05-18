package com.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Task {

	public static void main(String[] args) {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost/sravya","root","kalyani@2004");
		PreparedStatement ps=con.prepareStatement("select * from moive");
//	int qurey=ps.executeUpdate("insert into moive values('five',70000,'Dhanush','Sruthi','vvv',current_date()");
		ResultSet rs= ps.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getString("Title")+"  -  "+rs.getString("Budget")+"  -  "+rs.getString("Hero")+"  -  "
		+rs.getString("Heroine")+"  -  "+rs.getString("Director")+"  -  "+rs.getString("Releaseddate"));
			
		}
		}
			
	catch(Exception e) {
			System.out.println(e);
		}
	}
		

}
