package condition;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class InterviewTest {
   public static void main (String [] args) {
	   int [] num= {10,25,5,7,78,25,26,27,100};
	   int max=Integer.MIN_VALUE;
	   int sec_max=Integer.MIN_VALUE;
	   for(int i=0;i<num.length;i++) {
		   if(num[i]>max) {
			   sec_max=max;
			   max=num[i];			   
		   }
		   else if(num[i]>sec_max && max!=num[i]) {
			   sec_max=num[i];
			   
		   }
		   
	   }
	   System.out.println(sec_max);
	   
	   String a="listen";
	   String b="silnt";
	   if(a.length()==b.length()) {
		   a=a.chars().sorted().mapToObj(x->String.valueOf((char)x)).collect(Collectors.joining());
		   b=b.chars().sorted().mapToObj(y->String.valueOf((char)y)).collect(Collectors.joining());
		   if(a.equals(b)) {
			   System.out.println("Anagram");
		   }
		   
	   }
	   else {
		   System.out.println("Not Anagram");
	   }
	   
	   int num1=143;
	   int length=String.valueOf(num1).length();
	   int sum1=String.valueOf(num1).chars().map(x->(int) Math.pow(x-'0',length)).sum();
	   
	   int aa=8;
	   boolean isPrime=aa>1 && IntStream.range(2, aa).noneMatch(x->aa%x==0);
	   if (isPrime) {
		   System.out.println("Prime");
		
	} else {

		System.out.println("Not prime");
	}
	   
	   int aa1=10;
	   int bb=20;
	   aa1=aa1+bb;
	   bb=aa1-bb;
	   aa1=aa1-bb;
	   System.out.println(aa1);
	   System.out.println(bb);
	   
	  	   
   }
}
