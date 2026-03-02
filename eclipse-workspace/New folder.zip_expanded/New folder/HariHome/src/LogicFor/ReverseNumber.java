package LogicFor;

public class ReverseNumber {
	
	public static void main(String[] args) {
		
		//Forward
//		for (int i = 0; i <=5; i++) {
//			
//			for (int j = 0; j <=i; j++) {
//				
//				System.out.print(i);
//				
//			}
//			System.out.println();
//			
//		}
//		
//		//output
//		11
//		222
//		3333
//		44444
//		555555
		
		// backward
//		for (int i = 5; i >=0; i--) {
//			
//			for (int j = 0; j <=i; j++) {
//				
//				System.out.print(i);
//				
//			}
//			System.out.println();
//			
//		}
		//output
//		555555
//		44444
//		3333
//		222
//		11
//		0
		
		//forward
//		for (int i = 0; i <=5; i++) {
//			
//			for (int j = 0; j <=i; j++) {
//				System.out.print(j);
//				
//			}
//			
//			System.out.println();
//			
//		}
		
		//output
//		01
//		012
//		0123
//		01234
//		012345
		
for (int i = 0; i <=5; i++) {
			
			for (int j = 5; j >=i; j--) {
				System.out.print(j);
				
			}
			
			System.out.println();
			
		}
//output
//54321
//5432
//543
//54
//5
		
	}
	

}
