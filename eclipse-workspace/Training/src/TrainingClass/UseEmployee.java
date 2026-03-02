package TrainingClass;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class UseEmployee {
	
	public static void main(String[] args) {
		Employee e=new Employee(1,"Ajay", "Trainer", true, 23000);
		Employee e1=new Employee(2,"Arun", "Developer", true, 18000);
		Employee e2=new Employee(3,"Mathan", "Trainer", true, 21000);
		Employee e3=new Employee(4,"Nisha", "Developer", false, 35000);
		Employee e4=new Employee(5,"Nithiya", "NodeJs", false, 19000);
		
		List<Employee>emp=Arrays.asList(e,e1,e2,e3,e4);
		
		//
	
		List<Employee>MaleEmployee=emp.stream().filter(x->x.getSalary()>=20000).collect(Collectors.toList());
		
		MaleEmployee.forEach(x->System.out.println(x));
		
		System.out.println("########");
		
		List<String>Name=emp.stream().map(x->x.getName()).collect(Collectors.toList());
		
		System.out.println(Name);
		
		long count1=emp.stream().count();
		System.out.println("%%%%%%%%");
		
		System.out.println(count1);
		
		List<String>task=emp.stream().filter(x->x.getSalary()>=21000 && x.getSalary()<35000).
				map(x->x.getRole()).collect(Collectors.toList());
		System.out.println(task);
		
		float maxSalary =emp.stream().map(x->x.getSalary()).max(Comparable::compareTo).get();
		
		System.out.println(maxSalary);
		
		System.out.println("#######");
		
		Employee maxObject=emp.stream().min(Comparator.comparing(Employee::getSalary)).get();
		
		System.out.println(maxObject);
		
		List<Employee>Skip1=emp.stream().skip(3).collect(Collectors.toList());
		
		System.out.println(Skip1);
		
		List<Employee>Limit1=emp.stream().limit(2).collect(Collectors.toList());
		
		System.out.println(Limit1);
		
		//Specific Field default it come Ascendind order
		List<Float>SortedValue=emp.stream().map(x->x.getSalary()).sorted().collect(Collectors.toList());
		
		System.out.println(SortedValue);
		
		// Specific field in decending order
		List<Integer>Descending=emp.stream().map(x->x.getId()).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(Descending);
		
		// Object sorted for Ascendind order
		List<Employee>ObjectSort=emp.stream().sorted(Comparator.comparing(Employee::getName)).collect(Collectors.toList());
		System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
		
		ObjectSort.forEach(x->System.out.println(x));
		
		// Object sorted for decending order
		List<Employee>ObjectSort1=emp.stream().sorted(Comparator.comparing(Employee::getName).reversed()).collect(Collectors.toList());
		
		System.out.println("YYYYYYYYYYYYYYYYYYYYYY");
		
		ObjectSort1.forEach(x->System.out.println(x));
		
		Employee FindFirst=emp.stream().findFirst().get();
		
		System.out.println("FindFistValue");
		
		System.out.println(FindFirst);
		
		Employee SecondMax=emp.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst().get();
		
		System.out.println("Second Maximum");
		
		System.out.println(SecondMax);
		
		List<String>UniqueBrand=emp.stream().map(x->x.getRole()).distinct().collect(Collectors.toList());
		
		System.out.println("UniqueBrand "+UniqueBrand);
		
		boolean AnnyMatch=emp.stream().anyMatch(x->x.getName().equalsIgnoreCase("Ajay"));
		
		System.out.println(AnnyMatch);
		
		Set<String>SetBrand=emp.stream().map(x->x.getRole()).collect(Collectors.toSet());
		System.out.println(SetBrand);
		
		Map<Integer,Employee>mapEmployee=emp.stream().collect(Collectors.toMap(x->x.getId(), y->y));
		
		System.out.println(mapEmployee);
		
		int totalId=emp.stream().collect(Collectors.summingInt(x->x.getId()));
		
		System.out.println(totalId);
		
		Double salarySum=emp.stream().collect(Collectors.summingDouble(x->x.getSalary()));
		
		System.out.println(salarySum);
		
		Map<String,Long>GroupingBy1=emp.stream().collect(Collectors.groupingBy(x->x.getRole(),Collectors.counting()));
		
		System.out.println("Group the data");
		System.out.println(GroupingBy1);
		
		Map<String,List<Employee>>GroupingBy=emp.stream().collect(Collectors.groupingBy(x->x.getRole(),Collectors.toList()));
		
		System.out.println("GropingBy");
		
		GroupingBy.forEach((x,y)->System.out.println(x+" "+y));
		
		
		List<Float>Modify=emp.stream().map(x->{
			if(x.getRole().equalsIgnoreCase("Developer")){
				x.setSalary(x.getSalary()+x.getSalary()*10/100);
			}
			return x.getSalary();
			 
		}).collect(Collectors.toList());
		
		System.out.println(Modify);
		
		List<Integer>num=Arrays.asList(10,20,30,40);
		List<Integer>num1=Arrays.asList(40,20,10);
		
		List<List<Integer>>num3=Arrays.asList(num,num1);
		
		System.out.println(num3);
		
		List<Integer>flat=num3.stream().flatMap(x->x.stream()).collect(Collectors.toList());
		
		System.out.println(flat);
		
		
		
	}

}

class Employee {
	private int id;
	private String name;
	private String role;
	private boolean gender;
	private float salary;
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
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public boolean getGender() {
		return gender;
	}
	public void setGender(boolean gender) {
		this.gender = gender;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	
	public Employee(int id, String name, String role, boolean gender, float salary) {
		this.id = id;
		this.name = name;
		this.role = role;
		this.gender = gender;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", role=" + role + ", gender=" + gender + ", salary=" + salary
				;
	}
	
	
	
	
}
