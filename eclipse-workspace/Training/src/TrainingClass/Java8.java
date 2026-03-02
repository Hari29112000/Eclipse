package TrainingClass;

public class Java8 {
	
	public static void main(String[] args) {
		 
		St s1=new St();
		
		System.out.println(s1.a);
		
		System.out.println(s1.b);
		
          St s2=new St();
		
		System.out.println(s2.a);
		
		System.out.println(s2.b);
		
		
	}

}


class St {
	
	int a=10;
	
	static int b=20;
	
	public St() {
		a++;
		b++;
	}
}


