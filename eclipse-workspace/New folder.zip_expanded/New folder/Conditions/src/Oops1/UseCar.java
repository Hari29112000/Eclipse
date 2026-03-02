package Oops1;

public class UseCar {
	
	public static void main(String[] args) {
		
		Engine e=new Engine();
		e.brand="abcd";
		e.price=2500;
		e.cc=340;
		
		Car c=new Car();
		c.brand="Rolls";
		c.color="gray";
		c.price=12000;
		c.engine=e;
		
		System.out.println(c.brand+" "+c.color+" "+c.price+" "+c.engine.brand
				+" "+c.engine.cc+" "+c.engine.price);
	}

}
