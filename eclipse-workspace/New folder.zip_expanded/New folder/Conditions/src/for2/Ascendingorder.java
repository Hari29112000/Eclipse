package for2;

import java.util.Arrays;

public class Ascendingorder {

	public static void main(String[] args) {

		int[] num = { 12, 7, 8, 3, 18, 15 };

		for (int i = 0; i < num.length; i++) {

			for (int j = i + 1; j < num.length; j++) {

				if (num[i] > num[j]) {

					int tem = num[i];
					num[i] = num[j];
					num[j] = tem;
				}

			}
			
          System.out.println(num[i]);
		}
		
		System.out.println(Arrays.toString(num));

	}

}
