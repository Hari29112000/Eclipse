package Opps3;

public interface A {
	
	public void get();
 
}

interface B {
	
	public void getInterface();
}

class C implements A,B{
	
	public void get() {
		System.out.println("Interface A");
	}
	
	public void getInterface() {
		System.out.println("Interface b");
	}
	
	
}
