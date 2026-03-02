package Opps3;

public abstract class Vehicle {
	
	public String getName(String name) {
		return name;
	}
	
	public abstract int getPrice(int price); 

}

class bike extends Vehicle{

	
	public int getPrice(int price) {
		return price;
	}
	

}
