package com.javafundamental;

import java.util.Scanner;

public class Task4 {
	int stid;
	String stname;
	int telugu;
	int english;
	int maths;

	public static int total(int a, int b, int c) {
		int d =a + b + c;
		return d;
	}

	public static double average(double a, double b, double c) {
		double d = (a + b + c) / 3;
		return d;
	}
	

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		Task4 u1 = new Task4();
		System.out.println("ENTER STUDENT DATA:");
		System.out.println("enter id:");
		u1.stid = sc.nextInt();
		System.out.println("enter name:");
		u1.stname = sc.next();
		System.out.println("enter marks telugu , english, maths");
		int a = u1.telugu = sc.nextInt();
		int b = u1.english = sc.nextInt();
		int c = u1.maths = sc.nextInt();
		double e=average(a, b, c);
		int f=total(a,b,c);
		System.out.println(f);
		System.out.println(e);
		
		

	}
}
