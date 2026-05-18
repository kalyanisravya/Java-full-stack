package com.patterns;

public class Task22 {

	public static void main(String[] args) {
		
		for(int i=0;i<=5;i++) {
			int s=1;
			for(int j=0;j<5-i;j++) {
				System.out.print(" ");
//				if(j==3 )
			}
				for(int k=0;k<=i;k++) {
					System.out.print(s+" ");
					s=s*(i-k)/(k+1);
					
				}
				System.out.println();
			}
			
		

		
			
		
		

	}

}
