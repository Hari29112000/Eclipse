
package for2;

public class UseEmployee {
	public static void main(String[] args) {
		
		employee e1=new employee();
		
		e1.name="Viay";
		e1.age=28;
		e1.salary=20000;
		e1.gender="male";
		
		employee e2=new employee();
		
		e2.name="Prabhu";
		e2.age=32;
		e2.salary=25000;
		e2.gender="male";
		
employee e3=new employee();
		
		e3.name="Eniya";
		e3.age=22;
		e3.salary=18000;
		e3.gender="female";
		
employee e4=new employee();
		
		e4.name="Selvaperiya";
		e4.age=20;
		e4.salary=25000;
		e4.gender="female";
		
employee e5=new employee();
		
		e5.name="Raghu";
		e5.age=27;
		e5.salary=28000;
		e5.gender="male";
		
		employee [] emps= {e1,e2,e3,e4,e5};
		
//		print all the values
		
//		for (int i = 0; i < emps.length; i++) {
//			
//			System.out.println(emps[i].name+" "+emps[i].age+" "+emps[i].gender+" "+emps[i].salary);
//			
//		}
//		
//		print the age greater then 25
//		
//		for (int i = 0; i < emps.length; i++) {
//			
//			if (emps[i].age>25) {
//				System.out.println(emps[i].name+" "+emps[i].age+" "+emps[i].gender+" "+emps[i].salary);
//				
//			}
		
//		who are getting maximium salary
//		
//		employee max=emps[0];
//		
//		for (int i = 0; i < emps.length; i++) {
//			if (emps[i].salary>max.salary) {
//				
//				max=emps[i];
//				
//			}
//			
//		}
//		System.out.println(max.salary+" "+max.name+" "+max.age+" "+max.gender);
	
	//	Find the minimum age
		
//		employee min=emps[0]; 
//		
//		for (int i = 0; i < emps.length; i++) {
//			
//			if (emps[i].age<min.age) {
//				
//				min=emps[i];
//				
//			}
					
//			
//		}
//		System.out.println(min.age+" "+min.gender+" "+min.name+" "+min.salary);
	
//count the employee age between 25-30	
//			int count=0;
//		for (int i = 0; i < emps.length; i++) {
//			
//			if (emps[i].age >=25 && emps[i].age<=30) {
//				System.out.println(emps[i].name+" "+emps[i].age+" "+emps[i].gender+" "+emps[i].salary);
//				count++;
//				
//			}
//			
//		}
//		System.out.println(count);
		
	//	Find the female employee
		
//for (int i = 0; i < emps.length; i++) {
//	if (emps[i].gender.equals("female")) {
//		
//		System.out.println(emps[i].name+" "+emps[i].age+" "+emps[i].gender+" "+emps[i].salary);
//		
//	}
//	
//}	
		// Find the male employee
		
		for (int i = 0; i < emps.length; i++) {
			
			if (emps[i].gender.equals("male")) {
				
				System.out.println(emps[i].name+" "+emps[i].age+" "+emps[i].gender+" "+emps[i].salary);
				
			}
			
		}
		}
			
		
	}
 class employee {
	
	String name;
	int age;
	int salary;
	String gender;
	

}


