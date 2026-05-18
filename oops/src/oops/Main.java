package oops;

public class Main {

	public static void main(String[] args) {
		CurrentAccount c=new CurrentAccount(101,10000.0);
		 SavingsAccount s=new  SavingsAccount(102,10000.0);
		 c.calculateintrest();
		 s.calculateintrest();
		

	}

}
