package condition;

public class FindtheLargest {
public static void main(String[] args) {
	int a=50;
	int b=20;
	int c=70;
	int d=40;
	if (a>b && a>c && a>d) {
		System.out.println("a is the maximum value");
		
	}
	else if(b>a && b>c && b>d) {
		System.out.println("b is the maximum");

	}
	
	else if (c>a && c>b && c>d) {
		System.out.println("c is the maximum");
		
	} else  {
System.out.println("d is the maximum number");
	}
}
}
