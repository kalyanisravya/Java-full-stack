package oops;

public class Account {
	int id;
	double balance;
	public Account(int id, double balance) {
		super();
		this.id = id;
		this.balance = balance;
	}
	void calculateintrest() {
		System.out.println("intersert of accounts");
		double interset=balance *10;
	}

}
