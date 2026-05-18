package com.patterns;

public class Task16 {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
				}
			for(int k=i;k<5;k++) {
				System.out.print("  ");
			}
			
			for(int s=1;s<=i;s++) {
				System.out.print("*");
			}
			
			
			
			System.out.println();
		}
		for(int i=1;i<=4;i++) {
			for(int j=i;j<=4;j++) {
				System.out.print("*");
				}
			for(int k=1;k<=i;k++) {
				System.out.print("  ");
			}
			
			for(int s=i;s<=4;s++) {
				System.out.print("*");
			}
			
			
			
			System.out.println();
		}

	}

}
