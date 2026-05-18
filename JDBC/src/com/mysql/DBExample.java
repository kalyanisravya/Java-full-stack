package com.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBExample {

	public static void main(String[] args) {
		try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/ajay","root","kalyani@2004");
	Statement st=con.createStatement();
	int  query=st.executeUpdate("insert into student value(9,'jhon',100)");
	if(query>0) {
		System.out.println("1 row effected");
	}
	
	
	

	}
		catch(Exception e) {
			System.out.println(e);
		}

}
}