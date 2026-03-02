package LogicFor;

public class PrimeNumber {
public static void main(String[] args) {
	int num=36;
	boolean isPrime=true;
	for (int i = 2; i <num; i++) {
		
		if (num %  i==0) {
			isPrime=false;
		}
		
	}
	if (isPrime) {
		System.out.println(num+" it is a primenumber");
	} else {
System.out.println(num+" not prime number");
	}
}
}
