package Functions;

public class UseCalculator {
	
	public static void main(String[] args) {
		
		
		Calculator c=new Calculator();
		
		c.add(8, 7);
		c.sub();
		c.div(10,20);
		c.mul(20,30);
		c.ramainder(50, 45);
		System.out.println(c.div(10,20));
		System.out.println(c.mul(20,30));
		System.out.println(c.ramainder(45, 50));
		
		System.out.println(c.largestNumber(40, 30));
		
		System.out.println(c.thLargestNumber(30, 40, 20));
	}

}
