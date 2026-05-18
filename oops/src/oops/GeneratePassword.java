package oops;

import java.util.Random;

public class GeneratePassword extends Password {

	public static void main(String[] args) {
		String password = "";
		Random r = new Random();
		password = password + user();
		password=password+getchar(r.nextInt(90 - 65 + 1) + 65);
		password = password + specil(r.nextInt(15));
		System.out.println("Your password is:");
		System.out.println(password);

	}

}
