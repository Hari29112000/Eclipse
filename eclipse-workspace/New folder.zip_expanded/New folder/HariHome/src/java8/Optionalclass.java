package java8;

import java.util.Optional;

public class Optionalclass {
	
	public static void main(String [] args) {
		String a=null;
		String b="raghu";
		Optional <String> a1=Optional.ofNullable(a)
				;
		//System.out.println(a1);
		
		//int a1=0;
		
		Optional<String>a2=Optional.ofNullable(b);
		System.out.println(a2);
		
		String get=a1.get();
		System.out.println(get);
	}

}
