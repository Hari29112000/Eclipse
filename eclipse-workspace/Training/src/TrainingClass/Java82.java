package TrainingClass;

public class Java82 {
	
	public static void main(String[] args) {
		St3.getAge();
		
		st4 s=new st4();
		s.getName();
		
		St3 s1=new st4();
		
		s1.getName();
	}

}


interface St3 {
	public default void getName() {
		System.out.println("Nisha");
	}
	
	public static void getAge() {
		System.out.println("23");
	}
}

class st4 implements St3 {
	
	public  void getName() {
		System.out.println("Hari");
	}
	
}
