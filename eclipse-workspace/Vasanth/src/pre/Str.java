package pre;

public class Str {
	public static void main(String[]args) {
		String a="Vasanth";
		System.out.println(a.hashCode());
		a="Raj";
		System.out.println(a.hashCode());
		
		StringBuffer b= new StringBuffer(a);
		System.out.println(b.hashCode());
		b=b.append("Kumar");
		System.out.println(b.hashCode());
	}
}
