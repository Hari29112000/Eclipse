package condition;

public class FindTheVowels {
	
	public static void main(String[] args) {
		String word="hariharan";
		if (word.contains("a")||word.contains("e")||word.contains("i")||word.contains("o")||word.contains("u")) {
			
			System.out.println("The given string is vowels");
			
		} else {
			
			System.out.println("The given string is not a vowels");

		}
		
	}

}
