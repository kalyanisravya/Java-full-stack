package oops;

public class Task2 {

	public static void main(String[] args) {
		Laptop t=new Laptop("Apple",5000);
		SmartPhone s=new SmartPhone("oppo",512);
//		t.brand="Apple";
//		t.power=5000;
//		s.brand="oppo";
//		s.power=512;
		t.openlid();
		System.out.println("*********************************");

		s.makecall();
				

	}

}
