package TrainingClass;

public class UseFunction1 {
	
	public static void main(String[] args) {
		
		int [] b= {10,20,30,40};
		
		Total t=(c)->{
			
			int t1=0;
			for (int i = 0; i < c.length; i++) {
				
				t1=t1+c[i];
				
			}
			
			System.out.println(t1);
		};
		
		//t.getTotal(b);
		
		//MyClass m=new MyClass();
		
		Total t3=MyClass::getTotal;
		
		t3.getTotal(b);
		
	}

}


interface Total{
	
	public void getTotal(int [] a) ;
		
	
}


class MyClass {
	
	public static int getAdd() {
		int a=10;
		int b=20;
		int c=a+b;
		
		return c;
	}
	
	public static void getTotal(int [] a) {
		
		int sum=0;
		
		for (int i = 0; i < a.length; i++) {
			sum=sum+a[i];
		}
		
		System.out.println(sum);
		
	}
	
public static int  getTotal1(int [] a) {
		
		int sum=0;
		
		for (int i = 0; i < a.length; i++) {
			sum=sum+a[i];
		}
		
		return sum;
		
	}
	
	
}
