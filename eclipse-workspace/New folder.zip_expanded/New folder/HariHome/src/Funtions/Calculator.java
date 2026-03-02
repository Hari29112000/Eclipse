package Funtions;

public class Calculator {
public static void main(String[] args) {
	Calci c=new Calci();
	c.add(77,88);
	c.sub();
	System.out.println(c.mul(20,30));
	System.out.println(c.div(100,15));
	System.out.println(c.rem(37, 5));
}
}

class Calci {
	
	public void add(int a,int b) {
		System.out.println(a+b);
	}
	
	public void sub() {
		
		int a=10;
		int b=20;
		System.out.println(a-b);
	}
	
	public int mul(int a,int b) {
		int mul=a*b;
		return mul;
		}
	public int div(int a,int b) {
		int div=a/b;
		return div;
		}
	public int rem(int a,int b) {
		int rem=a%b;
		return rem;
		}
}
