package Opps3;  //Interface

public interface Car {	
	public String getName(String name) ;	
	public int getPrice(int price);
}

class SportsCar implements Car{
	public String getName(String name) {
		return name;
	}	
	public int getPrice(int price) {
		
		return price;
	}
	public String getColor(String color) {
		return color;
	}
	
}
