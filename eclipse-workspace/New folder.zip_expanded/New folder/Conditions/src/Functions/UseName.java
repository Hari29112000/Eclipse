package Functions;

public class UseName {
	
	public static void main(String[] args) {
		Name n1=new Name();
		n1.getName();
		n1.getName1("Haran");
		n1.getName2();
		n1.getName3("vijay");
		System.out.println(n1.getName2());
		System.out.println(n1.getName3("vijay"));
		
		String name=n1.getName3("xsxs");
		System.out.println(name);
				
	}

}
