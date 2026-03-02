package Collection2;

import java.util.HashMap;
import java.util.Iterator;

public class MapObject {
	
	public static void main(String[] args) {
		Employee e1=new Employee("HAri",345,25,"one year");
		Employee e2=new Employee("Abi",456,28,"fouryear");
		Employee e3=new Employee("karthik",567,22,"fresher");
		Employee e4=new Employee("sakthi",789,27,"threeyear");
		System.out.println(e1.hashCode());
		
		// Store the object 
		HashMap<Integer, Employee> emps = new HashMap<Integer, Employee>();
	// value inserting	
		emps.put(e1.getId(),e1);
		
		
		
		//System.out.println(emps);
		
		emps.put(e2.getId(),e2);
		
		//System.out.println(emps);
		
		emps.put(e3.getId(), e3);
		//System.out.println(emps);
		emps.put(e4.getId(), e4);
		//System.out.println(emps);
		
		//System.out.println(emps.get(e2.getId()).getName());
	    System.out.println(emps.get(e1));
		 
		// print the all the values using forEach loop 
//		emps.forEach((x,y)->{
//			System.out.println(x+" "+y);
//		});
		
		// using Iterator to print the values
//		Iterator<Employee> emp = emps.values().iterator();
//		while(emp.hasNext()) 
//		{
//			System.out.println(emp.next());
//		}
		
		Iterator<Employee> emp1=emps.values().iterator();                     /// TRY THIS WTH KEYSET
	//	while (emp1.hasNext()) {
//			System.out.println(emp1.next().getage());
		//	if (emp1.next().getId()<=25) {
		//		emp1.remove();
		//	}
			
		//}
	//	System.out.println("#############");
		
		
	//	Iterator<Integer>emp2=emps.keySet().iterator();
	//	while(emp2.hasNext()){
	//		if(emps.get(emp2.next()).getage()<=25) {
		//	    emp2.remove();
		//	}
			
	//	}
	//	System.out.println(emps);
		
	//	Employee max=e1;  // find the maximum age in enhanced for
		//for(Employee x:emps.values()) {
			//if(x.getage()>max.getage()) {
				//max=x;
				
		//	}
		//}
		//System.out.println(max);
		
	//	Employee max=e1;
	//	for(Integer x:emps.keySet()){
		//	if(emps.get(x).getId() > max.getId()){
			//	max=emps.get(x);
				
			//}
		//}
	//	System.out.println(max);
		
	  //  while(emp1.hasNext()) {
		//	System.out.println(emp1.next().getage());
		//}
		
	}

}

class Employee {
	
	private String name;
	private int id;
	private int age;
	private String experience;
	
	public void setName(String name) {
		this.name=name;
	}
	
	public void setId(int id) {
		this.id=id;
	}
	public void setage(int age) {
		this.age=age;
	}
	public void setexp(String experience) {
		this.experience=experience;
	}
	
	public String getName() {
		return name;
	}
	public int getId() {
		return id;
	}
	public int getage() {
		return age;
	}
	
	public String getExperience() {
		return experience;
	}
	
	Employee(String name,int age,int id,String experience){
		this.name=name;
		this.age=age;
		this.id=id;
		this.experience=experience;
	} 
	
	public String toString() {
		return name+" "+age+" "+id+" "+" "+experience;
	}
	
	
}
