package Oops1;

public class UseAc {
	
	public static void main(String[] args) {
		
		Ac ac1=new Ac("LGW",12000);
		System.out.println(ac1);
		ac1.setprice(ac1.getprice() + (ac1.getprice()*10/100));
ac1.setbrand("BMW");
		System.out.println(ac1);
	}

}
