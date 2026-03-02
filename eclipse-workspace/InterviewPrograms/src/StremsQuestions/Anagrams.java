package StremsQuestions;

import java.util.Objects;
import java.util.stream.Collectors;

public class Anagrams {
	
	public static void main(String[] args) {
		String x="listen";
		String y="silent";
		boolean isAnagram=findAnagram(x,y);
	//	System.out.println(x+" and "+y+" are anagrams : "+isAnagram);
		
		String x1=x.chars().sorted().mapToObj(xx-> String.valueOf((char)xx)).collect(Collectors.joining());
		System.out.println(x1);
		
		
	}
	
	public static boolean findAnagram (String a, String b) {
		if (a.length() != b.length()) return false;
		
		String sortedA=a.chars().sorted().mapToObj(x-> String.valueOf((char)x)).collect(Collectors.joining());
		String sortedB=b.chars().sorted().mapToObj(x-> String.valueOf((char)x)).collect(Collectors.joining());
		
	//	System.out.println(sortedA);
	//	System.out.println(sortedB);
		
		return Objects.equals(sortedA, sortedB);
	}
	

}
