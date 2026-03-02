package LogicFor;

public class vowelsString {
	
	public static void main(String[] args) {
		String a="Mathematics";
		int count=0;
		char[] b=a.toCharArray();
		
		for (int i = 0; i < b.length; i++) {
			
			if (b[i]=='a'||b[i]=='e'||b[i]=='i'||b[i]=='o'||b[i]=='u') {	
				
			}
			
			else {
				count++;
			}
			
		}
		
		System.out.println(count);
	}
	
	

}
