package com.javafundamental;

public class Test {
 int eid;
 String ename;
 int esal;
 
 public  void me() {
	Test t=new Test();
	t.eid=1;
	t.ename="sravya";
	t.esal=30000;
	System.out.println("employee id:" + t.eid);
	System.out.println("employee name:" + t.ename);
	System.out.println("employee salary:" + t.esal);
	t.bonous();
	System.out.println("                  ");
 
	Test t3=new Test();
	t3.eid=2;
	t3.ename="akash";
	t3.esal=50000;
	System.out.println("employee id:" + t3.eid);
	System.out.println("employee name:" + t3.ename);
	System.out.println("employee salary:" + t3.esal);
	t3.bonous();

}
 public void bonous() {
	 System.out.println("current salary:" +esal);
	  int bon = esal + (esal *20/100);
	  
	  System.out.println("Bonous amount" +(esal *20/100) );
	  System.out.println("After bonous:" +bon);
	  
	  
	 
 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test t1=new Test();
		t1.me();

	}

}
