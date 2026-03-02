package Oops2;//single level inheritance

public class UseCLass {
	
	public static void main(String[] args) {
		Teacher t1=new Teacher();
		t1.name="hariharan";
		t1.age=23;
		t1.isMale=true;
		t1.experience="2years";
		t1.salary=25000;
		System.out.println(t1.name+t1.age+t1.isMale);
		
	}

}

class Human{
	String name;
	int age;
	boolean isMale;
}

class Teacher extends Human {
	int salary;
	String experience;
}