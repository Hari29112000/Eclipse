package interviewTest;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ArmstrongNumber {
	
	public static void main(String[] args) {
		int num=9474;
		int n=String.valueOf(num).length();
		
		int sum=String.valueOf(num).chars().map(x->(int) Math.pow(x-'0', n)).sum();
	
		if (sum==num) {
			
			System.out.println("ArmstrongNumber");
			
		} else {
			System.out.println("Not Armstrong Number");

		}
		
		List<Integer>num1=Arrays.asList(73,153,9474,89,100);
		List<Integer>num2=num1.stream().filter(x->{
		int Length=String.valueOf(x).length();
		int sum1=String.valueOf(x).chars().map(y->(int) Math.pow(y-'0', Length)).sum();
		return sum1==x;}).collect(Collectors.toList());
		
		System.out.println(num2);
	}
	

}
