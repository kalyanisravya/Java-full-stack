package com.javafundamental;

public class Task16 {
	Double salary = 5000d;
	Double pf;
	Double gst;
	Double da;
	{
    da=(salary + (salary *3/100));
    pf=da - (da *8/100);
    gst=pf- (pf *6/100);
	}
   
   
   {
	   System.out.println("Acutal salary:" + salary);
	   System.out.println("After adding da:" +da);
	   System.out.println("After reducing pf:" +pf);
	   System.out.println("After reducing gst:" +gst);
   }
   
	public static void main(String ars[]) {
		Task16 obj=new Task16();
	 

	}
}
