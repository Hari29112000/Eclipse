package LogicFor;

public class FindUpperCase {
	
	public static void main(String[] args) {
		
		String a="OneSoFt";
		String b=a.toUpperCase();
		
//		for (int i = 0; i <a.length(); i++) {
//			
//			if (a.charAt(i)==b.charAt(i)) {
//				
//				System.out.println(a.charAt(i));
//				
//			} else {
//				
//				continue;
//
//			}
//			
//		}
		//output
//		O
//		S
//		
		
		//Find the Lowercaseto
		String c=a.toLowerCase();
		for (int i = 0; i < a.length(); i++) {
			if (a.charAt(i)==c.charAt(i)) {
				System.out.println(a.charAt(i));
			}
			
		}
	}

}
