package TrainingClass;

import java.util.Optional;

public class Optional1 {
	
	public static void main(String[] args) {
		
		String a=null;
		
		String b="Java";
		
		// of()
		
		Optional<String>b1=Optional.of(b);
		
		System.out.println(b1);
		
		Optional<String>a1=Optional.ofNullable(a);
		
		System.out.println(a1);
		
		// isPresent()
		
		boolean c=a1.isPresent();
		
		System.out.println(c);
		
		boolean c1=b1.isPresent();
		
		System.out.println(c1);
		
		// isEmpty()
		
		boolean d=a1.isEmpty();
		
		System.out.println(d);
		
		boolean d1=b1.isEmpty();
		
		System.out.println(d1);
		
		String ab=a1.orElse("Python");
		
		System.out.println(ab);
		
		String ab1=a1.orElseThrow();
		
		System.out.println(ab1);
		
		String ab2=b1.get();
		
		System.out.println(ab2);
		
		String ab3=a1.get();
		
		//System.out.println(ab3);
		
		
		
		
	}

}
