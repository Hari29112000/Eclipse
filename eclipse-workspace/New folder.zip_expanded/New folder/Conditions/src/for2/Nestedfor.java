package for2;

public class Nestedfor {
	
	public static void main(String[] args) {
//		for (int i = 0; i <5; i++) {
//			for (int j = 0; j <i; j++) {
//				System.out.print(i);
//				
//			}
//			System.out.println();
//			
//		}
		
//		for (int i = 0; i < 5; i++) {
//			for (int j = 0; j < i; j++) {
//				System.out.print(i+" ");
//				
//			}
//			System.out.println(" ");
//			
//		}
		String a="language";
		char[]b=a.toCharArray();
		for (int i = 0; i < b.length; i++) {
			int count=0;
			for (int j = i+1; j < b.length; j++) {
				if (b[i]==b[j]) {
					count++;
					b[j]='$';
					
				}
			}
				if (count>0 && b[i]!='$') {
					System.out.println(b[i]+" "+count);
					
				}
				
			}
			
		}
	}


