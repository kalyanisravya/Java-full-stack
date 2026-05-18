package com.patterns;

public class Task21 {

	public static void main(String[] args) {
		int count=4;
		int  count1=count/2;
		char c='A';
		for(int i=0;i<=4;i++) {
			for(int j=0;j<count;j++) {
				System.out.print(" ");
			}
			System.out.print(c++);
			count--;
			
		}
		System.out.println();
		
		
		

	}

}
