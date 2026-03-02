package opps2;

public class Human1 {
	
	private String name;
	private int age;
	
	public Human1(String name,int age) {
		this.name=name;
		this.age=age;		
	}
	
	public String toString() {
		return name+" "+age;
	}

}

class worker extends Human1{
	
	private String experiene;
	private int salary;

	public worker(String name,int age,String experiene,int salary) {
		
	super(name,age);
	this.experiene=experiene;
	this.salary=salary;
		
	}
	
	public String toString() {
		
		return super.toString()+" "+experiene+" "+salary;
	}
	
}
