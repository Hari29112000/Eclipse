package interviewTest;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Anagram {

	public static void main(String[] args) {
		String a="listen";
		String b="silent";
		
		boolean isAnagram =a.length()==b.length() && Arrays.equals(a.chars().sorted().toArray(), a.chars().sorted().toArray());
		System.out.println(isAnagram?"True":"false");
		
		if (a.length()==b.length()) {
			String a1=a.chars().sorted().mapToObj(x->String.valueOf((char)x)).collect(Collectors.joining());
			
			String b1=b.chars().sorted().mapToObj(x->String.valueOf((char)x)).collect(Collectors.joining());
			
			if (a1.equals(b1)) {
				System.out.println(a+" and "+b+" is Anagram");	
			}
			
		} else {
			System.out.println(a+" and "+b+" is NotAnagram");

		}
	}
}
