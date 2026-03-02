package ObjectStreams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class UseEmployee {
	
	public static void main(String[] args) {
		Employee e=new Employee(1,"Hari","development",2,21000);
		Employee e1=new Employee(2,"Ajay","development",2.7f,25000);
		Employee e2=new Employee(3,"Mathan","development",1.5f,21000);
		Employee e3=new Employee(4,"Nithiya","Test",1,17000);
		Employee e4=new Employee(5,"Nisha","Test",3.5f,28000);
		Employee e5=new Employee(6,"Dhana","Test",1.5f,24000);
		Employee e6=new Employee(7,"Rahul","Hr",1,25000);
		Employee e7=new Employee(8,"Vichithra","Hr",0.6f,22000);
		Employee e8=new Employee(9,"Tamil","Admin",2,28000);
		Employee e9=new Employee(10,"Vicky","Admin",1,25000);
		
		List<Employee>emps=Arrays.asList(e,e1,e2,e3,e4,e5,e6,e7,e8,e9);
		
		System.out.println("Find the maximum salary only");		
		int max=emps.stream().map(x->x.getSalary()).distinct().max(Comparable::compareTo).get();
		System.out.println("Maximum salary is:"+max);
		System.out.println("                              ");
		
		
		System.out.println("Find the maximum salary object");
		Employee max1=emps.stream().max(Comparator.comparing(Employee::getSalary)).get();
		System.out.println(max1);
		System.out.println("                            ");
		
		System.out.println("Find the second maximum salary");
		int sec_max=emps.stream().map(x->x.getSalary()).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(sec_max);
		System.out.println("                         ");
		
		
		System.out.println("Find the second maximum salary object");
		Employee Sec_max1=emps.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).distinct().skip(1).findFirst().get();
		System.out.println(Sec_max1);
		System.out.println("                       ");
		
		
		System.out.println("Find the maximum salary in department wise");
		Map<String, Integer>dmax=emps.stream().collect(Collectors.groupingBy(x->x.getDeparment(),
				Collectors.collectingAndThen(Collectors.toList(), x->x.stream().map(y->y.getSalary()).distinct().max(Comparable::compareTo).get())));
		dmax.forEach((a,b)->System.out.println(a+"  "+b));
		System.out.println("                ");
		
		
		System.out.println("Department wise maximum salary object");	
		Map<String,Employee>domax=emps.stream().collect(Collectors.groupingBy(x->x.getDeparment(),
				Collectors.collectingAndThen(Collectors.toList(),list->list.stream().
						max(Comparator.comparing(Employee::getSalary)).get())));	
		domax.forEach((x,y)->System.out.println(x+" "+y));
		
		
		System.out.println("Find the deparment Wise second maximum salary");
		Map<String,Integer>dsmax=emps.stream().collect(Collectors.groupingBy(x->x.getDeparment(),
				Collectors.collectingAndThen(Collectors.toList(),list->list.stream().
						map(a->a.getSalary()).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get())));
		dsmax.forEach((a,b)->System.out.println(a+" "+b));
		System.out.println("              ");
		
		System.out.println("Find the deparment wise average salary");
		
		Map<String,Double>avgsal=emps.stream().collect(Collectors.groupingBy(x->x.getDeparment(),Collectors.averagingInt(x->x.getSalary())));
	avgsal.forEach((a,b)->System.out.println(a+" "+b));;
	System.out.println("                         ");	
	
//	Map.Entry<String,Double>avgmax=emps.stream().collect(Collectors.groupingBy(x->x.getSalary(),Collectors.averagingDouble(x->x.getSalary()))).
//			entrySet().stream().map(Map.Entry.comparingByValue());
	
	Map<String,List<Employee>>aaa=emps.stream().collect(Collectors.groupingBy(x->x.getDeparment(),
			Collectors.collectingAndThen(Collectors.toList(),x->{
				int secmax=x.stream().map(x1->x1.getSalary()).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
				return x.stream().filter(x1->x1.getSalary() == secmax).toList();
			})));
	
	aaa.forEach((x,y)->System.out.println(x+"=="+y));
	
	}

}


class Employee {
	private int id;
	private String name;
	private String deparment;
	private float experience;
	private int salary;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDeparment() {
		return deparment;
	}
	public void setDeparment(String deparment) {
		this.deparment = deparment;
	}
	public float getExperience() {
		return experience;
	}
	public void setExperience(float experience) {
		this.experience = experience;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public Employee(int id, String name, String deparment, float experience, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.deparment = deparment;
		this.experience = experience;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", deparment=" + deparment + ", experience=" + experience
				+ ", salary=" + salary + "]";
	}
	
}
