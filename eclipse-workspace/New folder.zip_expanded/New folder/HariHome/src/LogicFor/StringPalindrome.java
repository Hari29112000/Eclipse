package LogicFor;

public class StringPalindrome {
	
	public static void main(String[] args) {
		String st="madam";
		String st1="";
	for (int i = st.length()-1; i >=0; i--) {
		
		st1=st1+st.charAt(i);

		
	}	
	System.out.println(st1);
	if (st.equals(st1)) {
		System.out.print("palindrome yes");
	} else {
		
		System.out.print("not palindrome");

	}
	
	
	}

}
