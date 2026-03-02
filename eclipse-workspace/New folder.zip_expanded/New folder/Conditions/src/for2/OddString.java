package for2;

public class OddString {
	
	public static void main(String[] args) {
		 
		String [] names= {"HariHaran","Abitha","Gokul","Sakthivel","viay","prbhu"};
		for (int i = 0; i < names.length; i++) {
		// Find out the odd length of string;
		if (names[i].length()%2!=0) {
		System.out.println(names[i]);
							}
	
		}
		String max=names[0];
		for (int i = 0; i < names.length; i++) {
			
			if (names[i].length()>max.length()) {
				max=names[i];
			}
		
	}
		System.out.println("**********");
		System.out.println(max);

	}}
