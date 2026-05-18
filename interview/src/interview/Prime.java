package interview;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		Scanner sc=new  Scanner(System.in);
		System.out.println("start");
		int start=sc.nextInt();
		System.out.println("end");
		int end =sc.nextInt();
		
			for(int i=start;i<=end;i++) {
				if(isprime(i)) {
					System.out.println(i);
				}
			}
		}
		
		public static boolean isprime(int n) {
			for(int i=2;i<=n/2;i++) {
				if(n<=1)
				{
					return false;
				}
				if(n%i==0) {
					return false;
				}
				
			}
			return true;
			
		}

	
	}
	

