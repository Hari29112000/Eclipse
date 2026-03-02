package TrainingClass;

public class Java81 {
	
	public static void main(String[] args) {
		StaticMethode.getName();
	}
	
	static {
		
		System.out.println("I am the static block");
	}

}


class StaticMethode {
	
	public static void getName() {
		 String name="Mathi";
		 
		 System.out.println(name);
		
	}
	
	public void getClg() {
		System.out.println("VIT");
	}
}

class StaticMethode1 extends StaticMethode {
	
	
	
}

