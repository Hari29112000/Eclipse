package Oops1;

public class UseStoryBook {
	
	public static void main(String[] args) {
		
	
	StoryBook s1=new StoryBook(234,"Hari","Java",2500);
	System.out.println(s1);
	
	}
}


class StoryBook {
	
	private int id;
	private String author;
	private String title;
	private int price;
	
	public StoryBook(int id,String author,String title, int price) {
		
		this.id=id;
		this.author=author;
		this.title=title;
		this.price=price;
	}
	
	public String toString() {
		return " "+id+author+title+" "+price;
	}
}