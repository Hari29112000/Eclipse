package TrainingClass;

public class UseFunction {
	
	public static void main(String[] args) {
		function1 fc=(c,d)->c+d;
		
	//	System.out.println(fc.getadd(10, 20));
		
		function1 fc1=(c,d)->{
			if(c>d) {
				return c;
			}
			
			else {
				return d;
			}
		};
		
		System.out.println(fc1.getadd(30, 40));
		
	}

}




@FunctionalInterface
interface function1 {
	
	public int getadd(int a,int b);
	
	
}


//class fun implements function1 {
//
//	
//	public int getadd(int a, int b) {
//		
//		return a+b;
//	}
	

