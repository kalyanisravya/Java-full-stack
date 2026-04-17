package com.javafundamental;

import java.util.Scanner;

public class Task26 {

	static float areaoftriangle(float b, float h) {
		float at = 0.5f * b * h;
		return at;

	}

	static double areaofcircle(double r) {
		double ac = Math.PI * r * r;
		return ac;
	}

	static float areaofrectangle(float l, float b) {
		float ar = l * b;
		return ar;
	}

     static  int areaofsquare(int s) {
 
			int sk= s * s;
			return sk;
}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER TRIANGLE BASE:");
		float b = sc.nextFloat();
		System.out.println("ENTER TRIANGLE HEIGHT:");
		float h = sc.nextFloat();
		float att = areaoftriangle(b, h);
	

		System.out.println("AREA OF TRIANGLE:" + att);
		System.err.println("________________________________");
		
		System.out.println("ENTER RADIUS OF CIRCLE");
		
		float r = sc.nextFloat();

		double acc = areaofcircle(r);
		System.out.println("AREA OF CIRCLE: " + acc);
		System.err.println("_____________________________________");

		System.out.println("ENTER BREATH OF RECTANGLE:");
		float br = sc.nextFloat();
		System.out.println("ENTER LENGTH OF RECTANGLE:");
		float ln = sc.nextFloat();
		float arr = areaofrectangle(br, ln);
		System.out.println("AREA OF RECTANGLE:" + arr);
		System.err.println("_____________________________________");

		System.out.println("ENTER SIDE OF SQUARE:");
		int s = sc.nextInt();
		int sss = areaofsquare(s);
		System.out.println("AREA OF TRIANGLE:" + sss);

	}

}
