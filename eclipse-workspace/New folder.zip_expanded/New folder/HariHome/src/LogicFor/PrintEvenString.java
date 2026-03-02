package LogicFor;

public class PrintEvenString {
	
	public static void main(String[] args) {
		String a="Mobile";
		
		for (int i = 0; i < a.length(); i++) {
			
			if (i%2==0) {
				
				System.out.println(a.charAt(i));
				
			}
			
		}
	}

}
