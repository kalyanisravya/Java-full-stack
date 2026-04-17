package com.methods;

public class Task {
	public static void a() {
		System.out.println("a is printed");
		b();
	}
	public static void b() {
		System.out.println("b is printed");
		
		
	}
	public void c() {
		System.out.println("c is printed");
		d();
	}
	public void d() {
		System.out.println("d is printed");
		a();
		
		
	}


	public static void main(String[] args) {
	System.out.println("main method started");
	
	}
    static {
    	Task t=new Task();
    	t.c();
    }
	}
