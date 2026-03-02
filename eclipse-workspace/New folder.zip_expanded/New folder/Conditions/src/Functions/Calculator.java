package Functions;

public class Calculator {
	
	public void add(int a,int b) {
		int temp=a+b;
		System.out.println(temp);
	}
	
	public void sub() {
		
		System.out.println(50-10);
	}
	public int mul(int a,int b) {
		
		return a*b;
	}
	
	public int div(int a,int b) {
		
		return a/b;
		
	}
	
	public int ramainder(int a,int b) {
		
		return a%b;
		
	}
	
	public int largestNumber(int a,int b) {
		
		if (a>b) {
			
			return a;
			
		} else {
			
			return b;

		}
				
	}
	
	public int thLargestNumber(int a,int b,int c) {
		
		if (a>b && a>c) {
			
			return a;
			
		}  else if (b>a && b>c) {
			
			return b;

		}
		
		else {
			return c;
		}
		
	}
	

}
