package com.javafundamental;

public class Task25 {
static void method1(int a,int b) {
	int c=a+b;
	System.out.println(c);
	method2(c,30);
	
	
}
static void method2(int d,int e) {
	int f=d+e;
	System.out.println(f);
	Task25 t1=new Task25();
	t1.method3(f,40);
	
	
	
} 
void method3(int a,int b) {
	int g=a+b;
	System.out.println(g);
	
	method4(g,50);
	
	
}
void method4(int a,int b) {
	int h=a+b;
	System.out.println(h);
	
}
public static void main(String args[]) {
	method1(10,20);

	
	
}
}