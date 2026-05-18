package com.patterns;

public class Task20 {

	public static void main(String[] args) {
		char c='A';
		int s=0;

		for(int i=1;i<=5;i++) {
			for(int j=i;j<5;j++) {
				System.out.print("  ");
			}
				for(int k=1;k<=i+s;k++) {
					System.out.print(c +" ");
					
					
				}
				s++;
				c++;
				System.out.println();
			}
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("  ");
			}
				for(int k=0;k<=i+s;k++) {
					System.out.print(c +" ");
					
					
				}
				s=s-3;
				c++;
				System.out.println();
			}
			
		}

		}
