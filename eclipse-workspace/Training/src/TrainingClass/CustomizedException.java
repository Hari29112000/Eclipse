package TrainingClass;

public class CustomizedException {
	
	public static void main(String[] args) throws PasswordException {
		String userName="Admin";
		String password="Admin@123";
		
		try {
			
		
		if (userName.equals("Admi")&&password.equals("Admin@123")) {
			
			System.out.println("login Successfull");
			
		} else {
			
			throw new PasswordException("Password and username is incorrect");	
		}
	}
		
	 catch (PasswordException pe) {
		System.out.println(pe.getMessage());
	}

}
	}

class PasswordException extends Exception {
	
	public PasswordException(String a) {
		
		super(a);
		
	}
	
}
