package opps2;// polymorphism overloading

public class UseCalci {
	
	public static void main(String[] args) {
		
		calci c=new calci();
		System.out.println(c.getsum(35,45));
		System.out.println(c.getsum(56,66,76));
		int [] a= {25,26,27,28};
		System.out.println(c.getsum(a));
		
	}

}
class calci {
	
	
    public int getsum(int a,int b) {
    	return a+b;
    	
    }
    
    public int getsum(int a,int b,int c) {
    	
    	return a+b+c;
    }
    
    public int getsum(int [] a) {
    	int total=0;
    	for (int i = 0; i < a.length; i++) {
    		
			total=total+a[i];
		}
    	
    	return total;
    }

}

