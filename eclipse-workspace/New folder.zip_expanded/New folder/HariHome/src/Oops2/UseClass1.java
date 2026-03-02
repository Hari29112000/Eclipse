package Oops2;//Hierarchial inheritance

public class UseClass1 {
	public static void main(String[] args) {

	apple app=new apple();
	app.color="red";
	app.isSweet=true;
	app.price=250;
	
	System.out.println(app.color+
	app.isSweet+
	app.price);
	}

}

class Fruit {
	String name;
	int price;
}

class apple extends Fruit {
	
	String color;
	
	boolean isSweet;
	
	
}

class orange extends Fruit {
	
	String color;
	boolean isSweet;
	
}
