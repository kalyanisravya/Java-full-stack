package com.javafundamental;

import java.util.Scanner;

public class Task5 {
	int stid;
	String name;
	int telugu;
	int english;
	int maths;

	Task5(int stid, String name, int telugu, int english, int maths) {
		this.stid = stid;
		this.name = name;
		this.telugu = telugu;
		this.english = english;
		this.maths = maths;

	}

	public static void main(String[] args) {
		Task5 t = new Task5(1, "Nandhan", 99, 79, 89);
		Task5 t1 = new Task5(2, "Nivas", 99, 79, 89);
		Scanner sc = new Scanner(System.in);
		System.out.println("enter student id: ");
		int a = sc.nextInt();
		t.display(a);
		t1.display(a);

	}

	void display(int a) {
		if (this.stid == a) {
			System.out.println(stid);
			System.out.println(name);
			System.out.println(telugu);
			System.out.println(english);
			System.out.println(maths);
		}

	}

}
