package Oops1;

public class Ac {
	
	String brand;
	int price;
	
	public Ac(String brand,int price) {		
		this.brand=brand;
		this.price=price;		
	}
	public String toString() {
		return brand+" "+price;
	}
	
	public void setbrand(String brand) {
		this.brand=brand;
	}
	public void setprice(int price) {
		this.price=price;
	}
	public String getbrand() {
		return brand;
		
	}
	
	public int getprice() {
		return price;
	}

}
