package oops;

public class PersonalLoan extends Loan {

	public static void main(String args[]) {

		int cibil = getcibilscore();
		double salary = getsalary();
		int age = getage();
		

		if (cibil >= 750 && salary >= 100000.00 && age >= 25 && isValidAadhaar() && isValidPAN() && isValidPhone()) {

			System.out.println("Your loan is approved!!!");
			System.out.println("Interst rate is:"+RIO());
			System.out.println("*************Enter your details************");
			System.out.println(getcustomerdetails());
			
			submitdetails();
			
		} else {
			System.out.println("Loan rejected.");
		}
	}
}