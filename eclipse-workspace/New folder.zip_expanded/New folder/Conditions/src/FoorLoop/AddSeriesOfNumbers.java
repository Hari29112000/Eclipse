package FoorLoop;

public class AddSeriesOfNumbers {

	public static void main(String[] args) {
		
//		int temp=0;
//		for (int i = 300; i <=500; i++) {
//			temp=temp+i;
//			System.out.println(temp);
//		}
//		System.out.println(temp);
		
		int t1 =0;
		int t2 =0;
		
		for(int i = 1;i<=3;i++) {
			t1=t1+i;
			t2= t1+t2;
		}
		System.out.println(t2);
		
	}
}
