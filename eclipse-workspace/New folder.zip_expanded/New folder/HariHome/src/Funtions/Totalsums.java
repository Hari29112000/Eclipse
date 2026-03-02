package Funtions;

public class Totalsums {

	public static void main(String[] args) {
		sum s=new sum();
		int [] a= {2,3,5,6,8,};
		System.out.println(s.total(a));
		int [] b= {4,6,83,9,};
		s.even(b);
		int [] c= {1,2,3,4,5,6,7,8};
		System.out.println(s.odd(c));
	
	}
}

class sum {
	
	public int total(int [] a) {
		int t1=0;
		for (int i = 0; i < a.length; i++) {
			
			t1=t1+a[i];
		}
		
		return t1;
	}
	
	public void even(int [] b) {
		
		for (int i = 0; i < b.length; i++) {
			
			if (b[i]%2==0) {
				
				System.out.println(b[i]);
				
			}
			
		}
	}
	public float odd(int [] c) {
		int su=0;
		int co=0;
		for (int i = 0; i < c.length; i++) {
			
			if (c[i]%2!=0) {
				su=su+c[i];
				co++;
			}
			
		}
		float avg =su/co;
		return avg;
	}
}
