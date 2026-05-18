package oops;



public class SmartPhone extends Device {
	
	public SmartPhone(String brand,int power) {
		super(brand,power);
		
		
	}

	public  void  makecall() {
		System.out.println("smart phone detail");
		showDetails();
		
		
		
	}
 
   
}
//super() → calls parent constructor
//this() → calls same class constructor
//Never use static for object-specific data like brand, power