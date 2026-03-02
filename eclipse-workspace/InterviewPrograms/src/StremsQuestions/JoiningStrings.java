package StremsQuestions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class JoiningStrings {
	public static void main(String[] args) {
		String[] words = {"Java", "is", "awesome"};
		String result=String.join("-", words);
		System.out.println(result);
		
		System.out.println();
		String[] xx= {"Hari","is","a","java","developer"};
		String output=Arrays.stream(xx).collect(Collectors.joining(" "));
		//System.out.println(output);
		
		System.out.println();
		String[] yy= {"Hari","is","a","developer"};
		String outputs=Arrays.stream(yy).collect(Collectors.joining(" ","[", "]"));
	//	System.out.println(outputs);
		
		List<String>len=Arrays.stream(yy).filter(x->x.length()%2==0).collect(Collectors.toList());
	//	System.out.println(len);
		
		Integer maxlenth=Arrays.stream(yy).map(x->x.length()).max(Comparable::compareTo).get();
		System.out.println(maxlenth);
		String max=Arrays.stream(yy).max(Comparator.comparingInt(String::length)).get();
		System.out.println(max);
		
		Integer [] nums= {100,2011,154,123,55};
		List<Integer>even=Arrays.stream(nums).filter(x->x%2==0).collect(Collectors.toList());
	//	System.out.println(even);
		Integer maxNum=Arrays.stream(nums).map(x->x).max(Comparable::compareTo).get();
	//	System.out.println(maxNum);
		
	//	double avg = Arrays.stream(nums).collect(Collectors.averagingInt(Integer::intValues));
		double avg = Arrays.stream(nums)
                .collect(Collectors.averagingInt(Integer::intValue));
		System.out.println(avg);

		
	}
	

}
