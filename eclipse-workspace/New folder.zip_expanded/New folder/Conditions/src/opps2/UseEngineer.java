package opps2;

public class UseEngineer {
public static void main(String[] args) {
	Engineer e1=new Engineer();
	e1.name="HariHaran";
	e1.age=24;
	e1.experience=3;
	e1.salary=15000;
	e1.Qualification="B.E.CSE";
	e1.DateOfJoining=25;
	
	System.out.println(e1.name+" "+e1.age+" "+e1.experience+" "+e1.salary+" "+
	e1.Qualification+" "+e1.DateOfJoining);
}
}

class Human2{
	String name;
	int age;
}

class Employee extends Human2 {
	int experience;
	int salary;
}

class Engineer extends Employee {
	String Qualification;
	int DateOfJoining;
}
