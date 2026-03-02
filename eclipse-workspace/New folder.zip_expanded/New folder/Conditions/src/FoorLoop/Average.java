package FoorLoop;

public class Average {
	public static void main(String[] args) {
		int total=0;
		int count=0;
		for (int i = 0; i <=1000; i++) {
			
			total=total+i;
			count++;
			
		}
		float Average=total/count;
		System.out.println(Average);
	}

}
