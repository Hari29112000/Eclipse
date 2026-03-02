package collection1;

import java.util.ArrayList;

public class Arr1 {
	
	public static void main(String[] args) {
		
		// how  to use add(),remove(),get(),size(),set()  methods in ArrayList
		
		ArrayList<Integer> nums=new ArrayList<>();
	     nums.add(12);
	     nums.add(43);
	     nums.add(56);
	     nums.add(78);
	     nums.add(77);
	     System.out.println(nums);
	     System.out.println(nums.get(3));
	     System.out.println(nums.get(2));
	     System.out.println(nums.size());
	     nums.remove(0);
	     System.out.println(nums);
	     System.out.println(nums.size());
	     nums.set(3,57);
	     System.out.println(nums);
		
		// Using for loop for ArrayList
	/*	for (int i = 0; i <nums.size() ; i++) {
			System.out.println(nums.get(i));
			
		}*/
		
		// Find the even numbers
		
//		for (int i = 0; i < nums.size(); i++) {
//			
//			if (nums.get(i)%2==0) {
//				System.out.println("Even Number"+nums.get(i));
//				
//			}
//			
//			
//		}
		
		// Find the odd numbers
//		for (int i = 0; i < nums.size(); i++) {
//			
//			if (nums.get(i)%2!=0) {
//				
//				System.out.println("Odd numbers"+nums.get(i));
//				
//			}
//			
//		}
		
		// Using Fetchfor   loop
		
//		for(Integer a:nums) {
//			System.out.println(a);
//		}
//		
		// find even number for Using Fetch for loop
		
//		for (Integer b:nums) {
//			if (b%2==0) {
//				
//				System.out.println("Even number "+b);
//				
//			}
//		}
		
		// Using Foreach()loop print the ArrayList
		
//		nums.forEach(c->System.out.println(c) );
		
		// Using Foreach()loop print even number
		
	/*	nums.forEach(b-> {
			if (b%2==0) {
				
				System.out.println("Even number"+b);
				
			}
		});
		
		nums.forEach(d->{
			if (d%2!=0) {
				System.out.println("odd"+d);
				
			}
		});*/
	     System.out.println("*******");
		
		int max=nums.get(0);
		for(Integer x:nums) {
			if(x>max) {
				max=x;
			}
		}
		System.out.println(max);
		
		System.out.println("########");
		
	}

}
