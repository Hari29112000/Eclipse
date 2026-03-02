package TrainingClass;

public class Dem01 {

	
	public static void main(String[] args) {
		Dem01 d=new Dem01();
		d.getName();
	}
	
	// Stack overflow Error
	
	public void getName() {
		System.out.println("HariHaran");
		getName();
	}
}
