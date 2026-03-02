package ArraysStreams;

import java.util.Iterator;

public class SubArray {

	public static void main(String[] args) {
		int [] a= {1,0,1,0,1};
		int count=0;
		for (int i = 0; i < a.length; i++) {
			int sum=0;
			for (int j = i; j < a.length; j++) {
				sum=sum+a[j];
				if(sum==2) {
					//System.out.println(a[i]+" "+a[j]);
					count++;
				}
				
			}
				
		}
		System.out.println(count);
	}
}
