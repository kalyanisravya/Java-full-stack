package com.patterns;

import java.util.Random;
import java.util.Scanner;

public class Task17 {

	public static void main(String[] args) {
		Random r = new Random();
		int ran = r.nextInt(10);
		Scanner sc = new Scanner(System.in);
		int i=1;
		do {
			System.out.println("GUESS THE NUMBER");
			int g = sc.nextInt();
			if(ran==g) {
				System.out.println("$$$$  WIN THE GAME  $$$$");
				break;
			}
			else if(ran<g) {
				System.out.println("YOU ARE GREATER NEAR TO WIN");
			}
			else {
				System.out.println("YOU ARE LESSER NEAR TO WIN");
			}
			i++;
			if(i==4)
			System.out.println("*************GAME OVER************");
		}while(i<=3);
		
	
	}

}
