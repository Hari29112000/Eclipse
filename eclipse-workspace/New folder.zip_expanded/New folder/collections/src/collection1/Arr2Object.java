package collection1;

import java.util.ArrayList;

public class Arr2Object {
	
	public static void main(String[] args) {
		Employee emp1=new Employee("hari",4,15000,true);
		Employee emp2=new Employee("Ajay",3,21000,true);
		Employee emp3=new Employee("Akalya",5,18000,false);
		Employee emp4=new Employee("Abitha",2,25000,false);
		Employee emp5=new Employee("Viay",6,16000,true);
		
		ArrayList<Employee> emps=new ArrayList<>();
		
		emps.add(emp1);
		emps.add(emp2);
		emps.add(emp3);
		emps.add(emp4);
		emps.add(emp5);
//		System.out.println(emps.get(0));

		// print the all object using for loop
//		for (int i = 0; i < emps.size() ;i++) {
//			System.out.println(emps.get(i));
//			
//		}
//		
		// print the all object using fetch for
		
//		for(Employee x:emps) {
//			System.out.println(x);
//		}
		
		// print the male employee using fetch for
		
//		for(Employee x:emps) {
//			
//			if (x.getisMale()==true) {
//				
//				System.out.println(x);
//				
//			}
			
		//}
		
		// print the salary greater than 20000 using fetch for
		
//		for(Employee x:emps) {
//			
//			if (x.getsalary()>20000) {
//				System.out.println(x);
//			}
//		}
		
		// print the all object using foreach()lopp
	 //emps.forEach(d -> System.out.println(d));
		
		//print the female employee using  foreach()lopp
		
//		emps.forEach(e-> {
//			if (e.getisMale()==false) {
//				System.out.println(e);
//				
//			}
//		});
		
		// print the salary greater than 17000 using foreach() loop
		
//		emps.forEach(e-> {
//			if (e.getsalary()>17000) {
//				System.out.println(e);
//			}
//		});
		
		// print the salary for with in the range 17000 and 24000
		
//		emps.forEach(sa->{
//			
//			if (sa.getsalary()>17000 && sa.getsalary()<24000) {
//				System.out.println(sa);
//				
//			}
//		});
		
		//System.out.println("******************");
//	// Name starts with "A" using for Each() lopp	
//		emps.forEach(le->{
//			if (le.getName().startsWith("A") && le.getsalary()>17000 && le.getsalary()<24000) {
//				
//				System.out.println(le);
//				
//			}
//		});
//		

		// one Arraylist kulla erukkura value va eduthu eppadi ennoru Arraylist la store pandrathu only for Male Employee
		
//		ArrayList<Employee> male=new ArrayList<>();
//		
//		emps.forEach( m->{
//			if (m.getisMale()==true) {
//				male.add(m);
//			}
//			
//		});
//		System.out.println(male);
//		System.out.println("********");
//		ArrayList<Employee> Female=new ArrayList<>();
//		emps.forEach(fe->{
//			if (fe.getisMale()==false) {
//				
//				Female.add(fe);
//				
//			}
//		});
//		System.out.println(Female);
		
		// Create another arraylist and store only the name
		
//		ArrayList<String>names=new ArrayList<>();
//		
//		emps.forEach(b-> {
//			names.add(b.getName());
//		});
//		
//		System.out.println(names);
		
	/*	ArrayList<Integer>id=new ArrayList();
		
		emps.forEach(x->{
			id.add(x.getid());
					});
		System.out.println(id); */
		
		
		Employee max=emps.get(0);
		
		
		
		for(Employee x:emps) {
			
			if(x.getsalary()>max.getsalary()) {
				
				max=x;
				
			}
			
		}
		
		System.out.println(max.getsalary()+" "+max.getid());
		
	
		
		
	}

}


class Employee {
	private String name;
	private int id;
	private int salary;
	private boolean isMale;
	
	public void setName(String name) {
		this.name=name;
	}
	public void setid(int id) {
		this.id=id;
	}
	public void setSalary(int salary) {
		this.salary=salary;
	}
	public void setisMale(boolean isMale) {
		this.isMale=isMale;
	}
	
	public String getName() {
		return name;
	}
	public int getid() {
		return id;
	}
	public int getsalary() {
		return salary;
	}
	public boolean getisMale() {
		return isMale;
	}
	
	public Employee (String name,int id,int salary,boolean isMale) {
		this.name=name;
		this.id=id;
		this.salary=salary;
		this.isMale=isMale;
	}
	
	public String toString() {
		return name+" "+id+" "+salary+" "+isMale;
	}
	
}