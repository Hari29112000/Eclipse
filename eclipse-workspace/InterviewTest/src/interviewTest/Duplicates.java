package interviewTest;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Duplicates {
public static void main(String[] args) {
	
	String name  = "banana";
	
	Map<Character,Long> reps = name.chars()
//			.peek(System.out::println)
			.mapToObj(x->(char) x)
			.collect(Collectors.groupingBy(x->x,Collectors.counting()));
	System.out.println(reps);
	
	List<Map.Entry<Character, Long>> dupChars = reps.entrySet().stream().filter(x->x.getValue()>1).collect(Collectors.toList());
	
	System.out.println(dupChars);
	
	List<Character> dupCharsonly = reps.entrySet().stream().filter(x->x.getValue()>1).map(x->x.getKey()).collect(Collectors.toList());

	System.out.println(dupCharsonly);
	
	Character firstDup = name.chars()
			.mapToObj(x->(char) x)
			.collect(Collectors.groupingBy(x->x,LinkedHashMap::new,Collectors.counting()))
			.entrySet().stream().filter(x->x.getValue()>1).map(x->x.getKey()).findFirst().get();
	
	System.out.println(firstDup);
}
}
