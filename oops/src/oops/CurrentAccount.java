package oops;

 class CurrentAccount  extends Account{

	 CurrentAccount(int id, double balance) {
		super(id, balance);
		
		
	}
	 
     @Override
	void calculateintrest() {
    	 double interset =balance *0.2;
    	 System.out.println("id:"+id);
    	 System.out.println("balance:"+balance);
    	 System.out.println("currentAccount salaray  "+interset);
     }
	
	

}
