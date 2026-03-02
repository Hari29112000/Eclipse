package DoWhile;

public class count {
	
	public static void main(String[] args) {
		
//		int num=1234;
//	int total=0;
//		while (num>0) {
//			
//			count++;
//			num=num/10;
//			
//		}
//		System.out.println(count);
	
//	while (num>0) {
//		
//		total=total+num%10;
//		num=num/10;
//		
//	}
//	
//	System.out.println(total);
		
//		int num=123;
//		int pal=0;
//		int temp=num;
//		while (num>0) {
//			int a=num%10;
//			pal=(pal*10)+a;
//			num=num/10;
//			
//		}
//		if (pal==temp) {
//			System.out.println("palindrome");
//		} else {
//			System.out.println("not palindrome");

//		}
		
		int num=153;
		int temp=num;
		int am=0;
		while (num>0) {
			
			int a=num%10;
			int b=a*a*a;
			am=am+b;
			num=num/10;
			
		}
		if (am==temp) {
			System.out.println("armstrong number");
			
		} else {
			System.out.println("not a armstrong number");

		}
	}

}
