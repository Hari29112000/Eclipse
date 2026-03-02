package interviewTest;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MaxSalaryEmployee {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
	            new Employee("Arun", "HR", 50000),
	            new Employee("Hari", "IT", 75000),
	            new Employee("Ajay", "HR", 62000),
	            new Employee("Nithiya", "IT", 87000),
	            new Employee("Nishanthi", "Finance", 65000)
	        );
		Map<String, Optional<Employee>> maxByDept = employees.stream().collect(Collectors.groupingBy(
				Employee::getDepartment,Collectors.maxBy(Comparator.comparingInt(Employee::getSalary)))); 

	        maxByDept.forEach((dept, emp) ->
	            System.out.println("Department: " + dept + ", Max Salary Employee: " + emp.get())
	        );
	        
	    System.out.println();
	    Map<String, Object> maxSalaryByDept = employees.stream()
	    	    .collect(Collectors.groupingBy( 
	    	        Employee::getDepartment,
	    	        Collectors.collectingAndThen(
	    	            Collectors.maxBy(Comparator.comparingInt(Employee::getSalary)),
	    	            emp -> emp.map(Employee::getSalary).orElse((int) 0.0)
	    	        )
	    	    ));
	    maxSalaryByDept.forEach((dept, sal) ->
        System.out.println("Department: " + dept + ", Max Salary: " + sal)
    );
	    
	    
	    //Employee with Maximum Salary
	    System.out.println();
	    Optional<Employee> maxSalaryEmp = employees.stream().max(Comparator.comparing(Employee::getSalary));
	        maxSalaryEmp.ifPresent(System.out::println);
	        
	        
	    //department with the highest average salary
	     System.out.println();
	     Map.Entry<String, Double> highestAvgDept =employees.stream().collect(Collectors.groupingBy(
	    		 Employee::getDepartment,Collectors.averagingInt(Employee::getSalary)))
	    		 .entrySet().stream().max(Map.Entry.comparingByValue()).get();
	        System.out.println("Department with highest average salary: " + highestAvgDept.getKey());
	        System.out.println("Average Salary: " + highestAvgDept.getValue());

	}

}

class Employee {
	String name;
    String department;
    int salary;

    public Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getSalary() { return salary; }
	
    @Override
    public String toString() {
        return name + " (" + salary + ")";
    }
}


