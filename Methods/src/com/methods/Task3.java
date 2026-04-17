package com.methods;

public class Task3 {

	static int count = 0;

	Task3() {
		count++;
	}

	public static void main(String args[]) {
		Task3 t1 = new Task3();
		Task3 t2 = new Task3();
		Task3 t3 = new Task3();
		Task3 t4 = new Task3();

//		
		System.out.println(count);

	}

}
