package Functions;

public class UseCars {
	
	public static void main(String[] args) {
		Cars car1=new Cars();
		car1.carName="RollsRoyche";
		car1.carColor="Sandle";
		car1.carPrice=12000;
		Cars car2=new Cars();
		car2.carName="Tata";
		car2.carColor="block";
		car2.carPrice=11000;
		Cars car3=new Cars();
		car3.carName="Maruthi";
		car3.carColor="white";
		car3.carPrice=10000;
		
		Cars [] c= {car1,car2,car3};
		
		car3.printCars(c);	
		
		
	}

}

class Cars {
	
	String carName;
	int carPrice;
	String carColor;
	public void printCars(Cars[] c) {
		for (int i = 0; i < c.length; i++) {
			
			System.out.println(c[i].carName+" "+c[i].carColor+" "+c[i].carPrice);
			
		}
	}

}

