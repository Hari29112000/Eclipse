package StremsQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class FindFirstDuplicate {
	public static void main(String[] args) {
		String a="programming";
		Set<Character> find = new HashSet<>();
		Optional<Character> dup=a.chars().mapToObj(x->(char)x).filter(x->!find.add(x)).findFirst();
		System.out.println(find);
		System.out.println(dup);
		if(dup.isPresent()) {
			System.out.println("First Duplicate Letter= "+dup.get());
		} else {
			System.out.println("No Duplicate Characters");
		}
		
//		
//		System.out.println();
//		String[] words = {"programming", "banana", "apple", "uniqe"};		
//		for(String xx: words) {
//			Set<Character> findword = new HashSet<>();
//			Optional<Character> worddupl=xx.chars().mapToObj(x->(char)x).filter(x-> !findword.add(x)).findFirst();
//			if(worddupl.isPresent()) {
//				System.out.println("First Duplicate in "+xx+" is "+worddupl.get());
//			} else {
//				System.out.println("No Duplicate letters in "+xx);
//			}
//		}
//		
//		System.out.println();
//		List<Integer>nums=Arrays.asList(1,2,3,4,5,2,3,1);
//		ArrayList<Integer> number=new ArrayList<>(nums);
//		Set<Integer>seen=new HashSet<>();
//		Optional<Integer> firstint=number.stream().filter(x-> !seen.add(x)).findFirst();
//		if(firstint.isPresent()) {
//			System.out.println("First Duplicate Integer is "+firstint.get());
//		} else {
//			System.out.println("No Duplicate Integer ");
//		}
//		
//		
//		//Using Linked List
//		System.out.println();
//		String input = "programming";
//        List<Character> characters = input.chars().mapToObj(c -> (char) c).collect(Collectors.toCollection(LinkedList::new));
//
//        Set<Character> seenn = new HashSet<>();
//        Optional<Character> firstDuplicate = characters.stream().filter(c -> !seenn.add(c)).findFirst();
//
//        System.out.println(firstDuplicate.isPresent()
//            ? "First Duplicate Character: " + firstDuplicate.get()
//            : "No Duplicates Found");
//	}
//	
		
		String s="Programming";
		Map<Character,Long>ss=s.chars().mapToObj(x-> (char) x).collect(Collectors.groupingBy(x->x,Collectors.counting())) ;
		System.out.println(ss);
	 Character ss1=ss.entrySet().stream().filter(x->x.getValue()>1).map(x->x.getKey()).findFirst().get();
	 System.out.println(ss1);

}}
