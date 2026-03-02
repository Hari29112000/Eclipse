package opps2;  //overriding

public class UseBank {
	
	public static void main(String[] args) {
		
		Bank b=new Bank();
		System.out.println(b.getInterest(1000));
		
		AxisBank a=new AxisBank();
		
		System.out.println(a.getInterest(1000));
	}

}

class Bank {
	
	public int getInterest(int amount) {
		
		return amount*10/100;	
	}
	
	
}

class AxisBank extends Bank {
	
	public int getInterest(int amount) {
		
		return amount*15/100;
		
	}
	
	}
