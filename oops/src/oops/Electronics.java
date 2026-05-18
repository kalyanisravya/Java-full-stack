package oops;
  class Electronics implements Product {
	 String Productname;
	  int price;
	 public Electronics(String productname, int price) {
		super();
		this.Productname = productname;
		this.price = price;
		
	}
	 @Override
	 public void buy(int quantity) {
		int totalprice=quantity*price;
		System.out.println("totalprice:"+totalprice);
	 }
	

}
class Clothing implements Product{
	 String Productname;
	 int price;
	 public Clothing(String productname, int price) {
		super();
		this.Productname = productname;
		this.price = price;
	 }
	 @Override
	 public void buy(int quantity) {
		// TODO Auto-generated method stub
			int totalprice=quantity*price;
			System.out.println("totalprice:"+totalprice);
		
	 }
	 
	 
 }
 class Grocery  implements Product{
	 String Productname;
	 int price;
	 public Grocery(String productname, int price) {
		super();
		this.Productname = productname;
		this.price = price;
	 }
	 @Override
	 public void buy(int quantity) {
		// TODO Auto-generated method stub
			int totalprice=quantity*price;
			System.out.println("totalprice:"+totalprice);
		
	 }
	 
	 
 }