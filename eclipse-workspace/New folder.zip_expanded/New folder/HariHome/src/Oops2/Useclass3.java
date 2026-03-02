package Oops2;//Using privete keyword in inheritance

public class Useclass3 {
	
	public static void main(String[] args) {
		worker w1=new worker("hariharn",25,"2years",25000);
		
		System.out.println(w1);
	}

}

class Human5 {
	private String name;
	private int age;
	
	public Human5(String name,int age){
		this.name=name;
		this.age=age;
	}
	public String toString() {
		return name+" "+age;
	}
		
}

class worker extends Human5{
	
	private String experinece;
	private int salary;
	
	worker(String name,int age,String experience,int saalry){
		super(name,age);
		this.experinece=experinece;
		this.salary=salary; }
		
		public String toString() {
			return super.toString()+" "+experinece+" "+salary;
		}
}

