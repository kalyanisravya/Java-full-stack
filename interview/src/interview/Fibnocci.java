package interview;

import java.util.Scanner;

public class Fibnocci {



	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter limit: ");
	        int n = sc.nextInt();

	        int a = 0;
	        int b = 1;

	        System.out.println("Fibonacci Series:");

	        while(a <= n) {
	            System.out.print(a + " ");

	            int c = a + b;
	            a = b;
	            b = c;
	        }
	    }
	}