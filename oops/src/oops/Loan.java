package oops;

import java.util.Scanner;

public class Loan {

	static Scanner sc = new Scanner(System.in);
	static String adress="";

	public static String getcustomerdetails() {
		System.out.println("Enter house number:");
		sc.nextLine();
		String houseno = sc.nextLine();
		System.out.println("Enter flat number:");

		String flat = sc.nextLine();
		System.out.println("Enter street number:");

		String street = sc.nextLine();
		System.out.println("Enter pincode number:");
		String pincode = sc.next();
		 adress="HOUSE NO:" + houseno + ",FLAT NO:" + flat + ",STREETNO:" + street + ",PINCODE:" + pincode;
		 return adress;

	}
	public static String RIO() {
		return "8.5";
	}

	public static void submitdetails() {
		System.out.println("YOUR DEAILS GOT SUBMITTED!!!");

	}

	public static int getcibilscore() {
		System.out.println("Enter cibil score:");
		return sc.nextInt();
	}

	public static double getsalary() {
		System.out.println("Enter salary:");
		return sc.nextDouble();
	}

	public static int getage() {
		System.out.println("Enter age:");
		return sc.nextInt();
	}

	public static boolean isValidAadhaar() {
		System.out.println("Enter Aadhaar number:");
		String aadhaar = sc.next();
		return aadhaar.matches("\\d{12}");
	}

	public static boolean isValidPAN() {
		System.out.println("Enter PAN number:");
		String pan = sc.next();
		return pan.matches("[A-Z]{5}[0-9]{4}[A-Z]");
	}

	public static boolean isValidPhone() {
		System.out.println("Enter phone number:");
		String phone = sc.next();
		return phone.matches("[6-9]\\d{9}");
	}
}