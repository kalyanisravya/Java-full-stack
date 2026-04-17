package com.javafundamental;

public class Task {
	String studentname;
	int studentid;
	int studentage;
	String studentgender;
	int english;	
	int maths;
	int science;

	public static void main(String[] args) {
		Task t = new Task();
		t.studentname = "akash";
		t.studentid = 1;
		t.studentage = 21;
		t.studentgender = "M";
		t.english = 98;
		t.maths = 89;
		t.science = 90;
		t.me();

		System.out.println("***************************");
		System.out.println("                         ");

		Task t1 = new Task();
		t1.studentname = "abhi";
		t1.studentid = 2;
		t1.studentage = 22;
		t1.studentgender = "M";
		t1.english = 78;
		t1.maths = 99;
		t1.science = 80;
		t1.me();

	}

	public void me() {

		int add = english + maths + science;
		int average = add / 3;

		System.out.println("studentname:" + studentname);
		System.out.println("studentid:" + studentid);
		System.out.println("studentage:" + studentage);
		System.out.println("studentgender:" + studentgender);

		System.out.println("Total marks of student :" + add);
		System.out.println("average marks of student:" + average);

	}
}
