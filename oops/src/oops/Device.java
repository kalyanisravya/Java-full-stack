package oops;

public class Device {
	 String brand;
	 int power;
	 public Device(String brand, int power) {
	        this.brand = brand;
	        this.power = power;
	    }

	    public void showDetails() {
	        System.out.println("Brand: " + brand);
	        System.out.println("Power: " + power);
	    }
	}


