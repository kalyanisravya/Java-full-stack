package oops;

import java.util.Scanner;

public class Password {
	static Scanner sc = new Scanner(System.in);

	public static int user() {
		System.out.println("Enter your name:");
		String name = sc.next();
		int length = name.length();
		return length;

	}
	public static char getchar(int ASCIIValue) {
		char ch=(char) ASCIIValue;
		return ch;
		
		
	}

	public static String specil(int random) {
//     System.out.println("random number:"+ random);
		String ch = "";
		for (int i = 0; i < 3; i++) {
			char c = (char) (random + 33 + i);

			ch = ch + c;
		}
		return ch + random;

	}
}
