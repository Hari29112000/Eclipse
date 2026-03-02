package Functions;

public class sum {
	
	public static void main(String[] args) {
		
		sum s=new sum();
		
		int [] nums= {5,3,6,7};
		s.getSum(nums);
	System.out.println(s.getSum(nums));
	
	}
	
	
	public int getSum(int [] a) {
		
		int total=0;
		
		for (int i = 0; i < a.length; i++) {
			total=total+a[i];
		}
		
		return total;
		
	}

}
