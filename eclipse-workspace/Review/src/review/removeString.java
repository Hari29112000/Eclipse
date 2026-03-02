package review;

public class removeString {
	
	public static void main (String [] args) {
		String ans="";
		String b="I am prabhu I am from canada";
		String [] a = b.split(" ");
		for(int i=0;i<a.length;i++){
			
			
			for(int j=i+1;j<a.length;j++) {
				if(a[i].equals(a[j])){
						a[j] = "$";
				}
			}
			
		}
		
		for(int i=0; i<a.length; i++) {
			if(a[i] != "$") {
				System.out.print(a[i]+" ");
			}
		}
	
		
		
	}

}
