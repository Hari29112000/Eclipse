package for2;

public class ArrayCaps {
	public static void main(String[] args) {
		String[] names = {"Java","PYthon","c++"};
		for(int i =0;i<names.length;i++) {
			if(names[i].charAt(0)>='A' && names[i].charAt(0)<='Z' && names[i].charAt(1)>='a' && names[i].charAt(1)<='z') {
				System.out.println(names[i]);
			}
			
		}
	}

}
