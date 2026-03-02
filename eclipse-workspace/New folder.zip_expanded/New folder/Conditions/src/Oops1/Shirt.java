package Oops1;

public class Shirt {
	
	private String brand;
	private int price;
	private boolean isChecked;
	
	public void setbrand(String brand) {		
		this.brand=brand;		
	}
	public void setprice(int price) {
		this.price=price;
	}
	public void setchecked(boolean isChecked) {
		this.isChecked=isChecked;
	}
	
	public String getbrand() {
		return brand;
	}
	public int getprice() {
		return price;
	}
	public boolean getchecked() {
		return isChecked;
	}
	
}
