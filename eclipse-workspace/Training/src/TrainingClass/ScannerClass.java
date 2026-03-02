package TrainingClass;

import java.util.Scanner;

public class ScannerClass {
	
	static Scanner a=new Scanner(System.in);
	
	public static void main(String[] args) {
		
//		System.out.println("Enter the Number");
//		
//		int a1=a.nextInt();
//		
//		System.out.println("Enter the second number");
//		
//		int b=a.nextInt();
//		
//		int c=a1+b;
//		
//		System.out.println(c);
		
		System.out.println("Enter the value");
		
		String st=a.next();
		
		String st1="";
		
		for (int i = st.length()-1; i >=0; i--) {
			st1=st1+st.charAt(i);
			
		}
		
		if (st.equalsIgnoreCase(st1)) {
			
			System.out.println("Palindrome");
			
		} else {
			
			System.out.println();

		}
		
		
		
	}

}
