package for2;

public class ArrayIteration {
	public static void main(String[] args) {
		int [] num= {25,34,5678,89};
		
		// pint the number
//		for (int i = 0; i < num.length; i++) {
//			
//			System.out.println(num[i]);
//			
//		}
		
		// print the count
//		int count=0;
//		for (int i = 0; i < num.length; i++) {
//			
//			if (num[i]%2==0) {
//				count++;
//			}
//			
//		}
//		System.out.println(count);
		
		//Find the maximum
//		int max=num[0];
//		for (int i = 0; i < num.length; i++) {
//			if (num[i]>max) {
//				max=num[i];
//				
//			}
//		}
//		System.out.println(max);
		
		//Find the minimum
		
		int min=num[0];
		for (int j = 0; j < num.length; j++) {
			if (num[j]<min) {
				
				min=num[j];
				
			}
			
		}
		System.out.println(min);
	}

}
