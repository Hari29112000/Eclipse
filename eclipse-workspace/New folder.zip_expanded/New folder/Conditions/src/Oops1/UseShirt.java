package Oops1;

public class UseShirt {
	public static void main(String[] args) {
		Shirt s1=new Shirt();
		s1.setbrand("otto");
		s1.setprice(750);
		s1.setchecked(true);
		
		System.out.println(s1.getbrand()+" "+s1.getprice()+" "+s1.getchecked());
		
	}

}
