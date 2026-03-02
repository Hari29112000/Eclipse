package Collection2;

import java.util.HashMap;

public class coll2 {
	
	public static void main(String[] args) {
		HashMap<Integer,String> student=new HashMap<>();
		student.put(345, "Rajini");
		student.put(346, "Kamal");
		student.put(347, "Vijay");
		student.put(348, "Ajith");
		
//		// print the values
//		System.out.println(student);
//		
//		// print the key values
//		
//		System.out.println(student.keySet());
//		
//		// print the values
//		
//		System.out.println(student.values());
//		
//		// remove one values and than print the elements
//		
//		student.remove(346);
//		System.out.println(student);
//		
//		// print the single value
//		
//		System.out.println(student.get(348));
		
//		// modifying the values with the help of keyvalues
//		student.put(347,"Brabhu");
//		
//		System.out.println(student);
		
		// print the all values using foreach loop
		
//		student.forEach((x,y)-> {
//System.out.println(x+" "+y);			
//		});
		
		// print only the values 
		
//		student.values().forEach(x-> {
//			System.out.println(x);
//		});
		
		// print only the key values we have to use keyset() to access both the values
		
//		student.keySet().forEach(x->{
//			System.out.println(x+" "+student.get(x)); 
//		});
		
		// Using enhanced for to print  the values only
		
//		for(String x:student.values()) {
//			System.out.println(x);
//		}
		
		// Using enhanced for to print key values we have to use keyset() to access both the values
		
		for(Integer x:student.keySet()) {
			System.out.println(x+" "+student.get(x));
		}
		
	}

}
