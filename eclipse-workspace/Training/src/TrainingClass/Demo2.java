package TrainingClass;

public class Demo2 {
	
	public static void main(String[] args)  {
		
		// Arithmatic Exception
		
		int a=10;
		
		int b=20;
		
		int c=a/b;
		
		//System.out.println(c);
		
		int d=20;
		try {
		int e=d/c;
		}
		
		catch(ArithmeticException ae) {
		//	System.out.println(ae.getMessage());
			
			//ae.printStackTrace();
		}
		
		finally {
			
		//	System.out.println("Ecxeption Handled");
		}
		
		//NullPointer Excetion
		
		String a1=null;
		try {
			String a2=a1.toLowerCase();
			System.out.println(a2);
			
		} catch (NullPointerException e) {
			
			//System.out.println(e.getMessage());
			
		//	e.printStackTrace();
		}
		
		//NumberFormat Excetion
		
		String a2="10a";
		
		try {
		
		int b1=Integer.parseInt(a2);
		
		}
		catch (NumberFormatException ne) {
			
			//System.out.println(ne.getMessage());
		}
		
		//IOBE
		
		// SIOBE
		
		String c1="JavaPrograms";
		
		try {
			char c2=c1.charAt(14);
			
		} catch (StringIndexOutOfBoundsException e) {
			
			System.out.println("Exception Handled");
		}
		
		// AIOBE
		
		int [] nums= {10,20,30,40};
		try {
			System.out.println(nums[5]);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		// Mulitiple Catch Block
		
		String [] name = {"Java","Python","Html","Css"};
		
		try {
		char ch=name[3].charAt(4);
		}
		
		catch (ArithmeticException ae) {
			
		}
		
      catch (StringIndexOutOfBoundsException se) {
			
		}
      catch (ArrayIndexOutOfBoundsException ae) {
			
		}
		   
		
		
		
		
		
		
		
	}
}
