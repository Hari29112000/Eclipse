package StremsQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class indexprogram {
	
	public static void main(String[] args) {
		String a="cbaabbca";
		String b="abc";
		int c=b.length();
		List<String>aa=new ArrayList<String>();
		for (int i = 0; i <=a.length()-c; i++) {
			aa.add(a.substring(i,i+c));
			
		}
		
		System.out.println(aa);
		
		char[]bb=b.toCharArray();
		List<Integer>bb1=new ArrayList();
		for (int i = 0; i < aa.size(); i++) {
			
			char[]cc=aa.get(i).toCharArray();
			Arrays.sort(cc);
			Arrays.sort(bb);
			if (Arrays.equals(cc, bb)) {
				bb1.add(i);				
			}
			
		}
		System.out.println(bb1);
		
	}
	
	

}
