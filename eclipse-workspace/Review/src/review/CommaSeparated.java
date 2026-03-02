package review;

public class CommaSeparated {
	
	public static void main (String [] args) {
		String [] a=args[0].split(",");
		String name=a[0];
		int age=Integer.parseInt(a[1]);
		long PhoneNumber=Long.parseLong(a[2]);
		boolean isMale=Boolean.parseBoolean(a[3]);
		float weight=Float.parseFloat(a[4]);
		System.out.println("Name: "+name+", Age: "+age+", Phonenumber: "+PhoneNumber+", Gender: "+isMale+", Weight: "+weight);
		
	}
}
