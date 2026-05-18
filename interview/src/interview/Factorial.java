package interview;

import java.util.Scanner;

public class Factorial {
	public static int factorial(int n) {
		if(n==1||n==0) {
			return 1;
			
		}
		return n*factorial(n-1);
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("tell me how much");
		int n =sc.nextInt();
		int k=factorial(n);
		System.out.println(k);
		

	}

}
