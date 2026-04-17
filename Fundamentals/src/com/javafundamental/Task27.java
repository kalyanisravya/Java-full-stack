package com.javafundamental;

import java.util.Scanner;

public class Task27 {
static double empsal(double a) {
	double bonus= a + 1000.12;
	return bonus;
}
	public static void main(String[] args) {
      Scanner  sc=new Scanner(System.in);
      System.out.println("ENTER EMPLOYEE SALARY:");
     
      System.out.printf("AFTER ADDING BONOUS: %.3f" ,empsal(20000.23894));
	}

}
