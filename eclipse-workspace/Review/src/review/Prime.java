package review;

public class Prime {
	
	
	public static void main (String [] args) {
		
		boolean value=false;
		
		int k=11;
		for(int i=2;i<10;i++) {
			if(k%2==0) {
				value=true;
			}
			
		}
		if(!value) {
			System.out.println("prime number");
			
		}
		else {
			System.out.println("not prime number");		}
		
	}
	

}
