package com.javafundamental;

import java.util.Scanner;

public class Bank {
	static long ac;
	static String name;
	static double balance;
	static int pin;

	static double deposit(double a, double b) {
		return a + b;

	}

	static double withdraw(double a, double b) {
		return a - b;
	}

	public static void main(String[] args) {
		Bank u1 = new Bank();
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER ACCOUNT NUMBER:");
		u1.ac = sc.nextLong();
		System.out.println("ENTER YOUR NAME:");
		u1.name = sc.next();
		System.out.println("ENTER BALANCE:");
		u1.balance = sc.nextDouble();
		System.out.println("ENTER YOUR PIN NUMBER:");
		u1.pin = sc.nextInt();

		System.out.println("ENTER DEPOSITE MONEY:");
		double depo = sc.nextDouble();
		double d= deposit(balance, depo);
		System.out.println("TOTAL MONEY AFTER DEPOSITE:" + d);

		System.out.println("ENTER WITHDRAW AMOUNT:");
		double with = sc.nextDouble();
		System.out.println("AFTER WITHDRAW FECHING AMOUNT:" + withdraw(d, with));
		
		System.out.println("IF YOU WANT TO CHANGE YOUR PIN....PLEASE ENTER NEW PIN : ");
		int pin=sc.nextInt();
		System.out.println("YOUR UPDATED PIN IS:"+ pin);

	}

}
