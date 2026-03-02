package StremsQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ArmstrongNumber {
	public static void main(String[] args) {
		int num = 9474;  
        int n = String.valueOf(num).length();                 //Count the number of digits (n)
        int sums = String.valueOf(num)                        //Convert the number to a string
                    .chars()                                  //Get a stream of digits (This gives a stream of the character codes for '9', '4', '7', '4'.)
                    .map(x -> (int) Math.pow(x - '0', n))     //Raise each digit to the power n    ----  (x- '0')=>Convert characters to digits
                    .sum();
        if (sums == num) {
            System.out.println(num + " is an Armstrong number");
        } else {
            System.out.println(num + " is NOT an Armstrong number");
        }
        
        
        System.out.println();
        List<Integer>number=new ArrayList<>(Arrays.asList(153,9474,248,370,371));
        List<Integer>armsnum=number.stream().filter(numb->{
        	int n1=String.valueOf(numb).length();
        	int sumss=String.valueOf(numb).chars().map(x-> (int)Math.pow(x-'0', n1)).sum();
        	return sumss==numb;
        }).collect(Collectors.toList());
        System.out.println("Armstrong Numbers = "+armsnum);
	}

}
