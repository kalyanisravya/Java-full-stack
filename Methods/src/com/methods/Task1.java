package com.methods;

import java.util.Scanner;

public class Task1 {
	 static  double calculateitemtotal(double a,double b) {
	
	double c=a * b;
	return addGST(c,5);
		
	}

	public static double addGST(double a ,double b) {
		double c= a +(a * b/100);
		System.out.println("after adding gst:" +c);
		return adddeliverycharge(c,40);
		
		
	} 
	static double adddeliverycharge(double a, double b) {
		double c= a +b;
		System.out.println("after adding delivery charge:" + c);
		
		printbill(c);
		return c;
	}
	static  void printbill(double pb) {
		System.out.println("bill:" +pb);
		
		
	}
	
	public static void  main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER ITEM PRICE:");
		double price = sc.nextFloat();
		System.out.println("ENTER QUANTITY:");
		double quantity = sc.nextInt();
		calculateitemtotal(price, quantity);
		

	}

}
