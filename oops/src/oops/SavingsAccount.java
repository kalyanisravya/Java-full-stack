package oops;

 class SavingsAccount extends Account{

	 SavingsAccount(int id, double balance) {
		super(id, balance);
		
	}
	 @Override
void calculateintrest() {
	double interset=balance *0.6;
	 System.out.println("id:"+id);
	 System.out.println("balance:"+balance);
	System.out.println("saving account salary  "+interset);
}
}
