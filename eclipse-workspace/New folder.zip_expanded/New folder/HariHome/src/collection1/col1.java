package collection1;

import java.util.ArrayList;

public class col1 {
	public static void main(String[] args) {
		
		String [] a=args[0].split(",");
		
		Table table1=new Table(a[0],Integer.parseInt(a[1]),a[0]);
		
		String [] b=args[1].split(",");
		
		Table table2=new Table(b[0],Integer.parseInt(b[1]),b[0]);
		
		String []c=args[2].split(",");
		
		Table table3=new Table (c[0],Integer.parseInt(c[1]),c[2]);
		
		ArrayList<Table>tables=new ArrayList();
		
		for (int i = 0; i <tables.size(); i++) {
			
			System.out.println(tables.get(i));
				
			}
			
			
		}
	}



class Table {

	private String brand;
	private int price;
	private String material;
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public Table(String brand, int price, String material) {
		this.brand = brand;
		this.price = price;
		this.material = material;
	}
	@Override
	public String toString() {
		return "col1 [brand=" + brand + ", price=" + price + ", material=" + material + "]";
	}
	
	
}
