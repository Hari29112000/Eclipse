package scopeofbean;

public class StringMutable {
	
	public static void main(String[] args) {
		String a="java";
		System.out.println(a.hashCode());
		
		a=a.concat("Script");
		
		System.out.println(a.hashCode());
		
		StringBuffer x=new StringBuffer("Java");
		System.out.println(x.hashCode());
		x=x.append("String");
		
		System.out.println(x.hashCode());
	}

}
