package interfaces;

class OrderDetails{
	static int orderid;
	static String customername;
	static double Price;
	
	public OrderDetails(int orderid, String customername, double price) {
		this.orderid = orderid;
		this.customername = customername;
		this.Price = price;
	}

	public static void displaydetals() {
		System.out.println("Order details");
		System.out.println("orderid:"+orderid);
		System.out.println("customername:"+customername);
		System.out.println("price:"+Price);
		
	}
}
 class PizzaOredr extends OrderDetails implements FoodOrder{

	public PizzaOredr(int orderid, String customername, double price) {
		super( orderid,  customername,  price);
	}

	
	@Override
	public void preparefood() {
		System.out.println("preparing pizza");
		
		
	}
	
	
	
}
 class BurggerOrder extends OrderDetails implements FoodOrder{

	public BurggerOrder(int orderid, String customername, double price) {
		super(orderid,  customername,  price);
	}

	@Override
	public void preparefood() {
		
		
	}
	
	
}
public class Task {

	public static void main(String[] args) {
		PizzaOredr p=new PizzaOredr(101,"sravya",2000.0);
		p.preparefood();
		p.displaydetals();
		System.out.println("-------------------------------------------");
	
		BurggerOrder b=new BurggerOrder(102,"ajay",3000.0);
		b.preparefood();
		b.displaydetals();
		
		

	}

}
