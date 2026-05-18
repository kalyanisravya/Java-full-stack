package com.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;



public class Task3 {

	public static void insert() {
		try {
			 Connection con = Connect.getConnection();
			 PreparedStatement pt=con.prepareStatement("insert into Student values(?,?,?)");
			 pt.setInt(1,13);
			 pt.setString(2, "andhu");
			 pt.setInt(3, 500);
			 pt.executeUpdate();
			 pt.setInt(1,14);
			 pt.setString(2, "sindhu");
			 pt.setInt(3, 600);
			 int n=pt.executeUpdate();
				if(n>0)
				System.out.println("1 row affected");
				

		}catch(Exception e) {
			System.out.println(e);
		}
	}
	public static void display() {
		try {
			Connection con=Connect.getConnection();
			PreparedStatement pt=con.prepareStatement("select * from Student");
			ResultSet rs=pt.executeQuery();
			while(rs.next()){
				System.out.println(rs.getInt(1)+"--"+ rs.getString(2)+"--"+rs.getInt(3));
				
			}
			
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	public static void update() {
		try {
			Connection con=Connect.getConnection();
			PreparedStatement pt=con.prepareStatement("update Student set marks=600 where id=14");
			int n=pt.executeUpdate();
			if(n>0) {
				System.out.println("1 row updated");
			}
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	public static void delete() {
		try {
			Connection con=Connect.getConnection();
			PreparedStatement pt=con.prepareStatement("delete from Student  where id=14");
			int n=pt.executeUpdate();
			if(n>0) {
				System.out.println("1 row deleted");
			}
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	public static void main(String[] args) {
	Task3 t=new Task3();
	t.insert();
	System.out.println("********************************");
	t.display();
	System.out.println("********************************");
	t.update();
	System.out.println("********************************");
	t.delete();
	System.out.println("********************************");
	t.display();

	}

}
