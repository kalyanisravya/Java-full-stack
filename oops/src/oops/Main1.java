package oops;

public class Main1 {

	public static void main(String[] args) {
		Electronics e=new Electronics("Mixture",3000);
	
		
		System.out.println(e.Productname );
		System.out.println(e.price);
		e.buy(5);

		
		Clothing c=new Clothing("dress",5000);
		System.out.println(c.Productname );
		System.out.println(c.price);
		c.buy(2);
		
		Grocery g=new Grocery("Grocery",1000);
		System.out.println(g.Productname );
		System.out.println(g.price);
		g.buy(1);

	}

}
