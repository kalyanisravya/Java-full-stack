package com.methods;

import java.util.Scanner;

public class Trip {
public static String welcome() {
	String s="**********ZOOM CAR RENTALS*********";
	return s;
		
	    
	   
	}
public static int daily(int g) {
	return g;
}

	public static int  dailyprice(int a,int b) {
		int c=a *b;
		return c;
		
		
	

	}

	public static int insurance(int a) {
		return a;

	}
	public static int totalcost(int a ,int b) {
		int c=a+b;
		return c;
		
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		
		System.out.println(welcome()); 
		System.out.println("ENTER HOW MANY DAYS:");
		int a=sc.nextInt();
		System.out.println("ENTER RENT AMOUNT:");
		int G=sc.nextInt();
		int k=daily(G);
		int b=dailyprice(a,k);
		System.err.println("ENTER INSURANCE AMOUNT:");
		int c=sc.nextInt();
		int d=insurance(c);
		int e=totalcost(b,d);
		System.out.println("TOTAL AMOUNT:" + e);
		

	}

}
