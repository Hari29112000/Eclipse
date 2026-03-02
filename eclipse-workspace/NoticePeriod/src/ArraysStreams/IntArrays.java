package ArraysStreams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class IntArrays {
	
	public static void main(String[] args) {
		int [] nums= {10,12,13,15,21,20,45,42};
		
		System.out.println("Find the even number");
		List<Integer>xx=Arrays.stream(nums).boxed().filter(x->x%2==0).collect(Collectors.toList());
		System.out.println(xx);
		
		System.out.println("Find the maximum");
		Integer xx1=Arrays.stream(nums).boxed().max(Integer::compareTo).get();
		System.out.println(xx1);
		
		System.out.println("Find the second maximum");
		Integer xx2=Arrays.stream(nums).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(xx2);
		
		System.out.println("Find the maximum of the length String");
		String [] name= {"HariHaran","Ajay","Madhan","Manjula","Abitha"};
		
		String yy=Arrays.stream(name).max(Comparator.comparing(String::length)).get();
		System.out.println(yy);
		
		System.out.println("Find the second maximum length of the string ");
		String yy1=Arrays.stream(name).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();
		System.out.println(yy1);
		
		System.out.println("Joining the String array");
		
		String zz=Arrays.stream(name).collect(Collectors.joining(","));
		System.out.println(zz);
		
		int [] ab= {10,5,6,25,7,3,2,45};
		int max=Integer.MIN_VALUE;
		int sec_max=Integer.MIN_VALUE;
		for (int i = 0; i < ab.length; i++) {
			if (ab[i]>max) {
				sec_max=max;
				max=ab[i];
				
			} else if(ab[i]>sec_max&&ab[i]!=max) {
				sec_max=ab[i];

			}
			
		}
		
		System.out.println(sec_max);
		
		int min=Integer.MAX_VALUE;
		int sec_min=Integer.MAX_VALUE;
		for (int i = 0; i < ab.length; i++) {
			if (ab[i]<min) {
				sec_min=min;
				min=ab[i];
				
			} else if(ab[i]<sec_min && ab[i]!=min) {
				sec_min=ab[i];

			}
			
		}
		System.out.println(sec_min);
		
	}

}
