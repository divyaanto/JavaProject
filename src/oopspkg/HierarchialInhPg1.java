package oopspkg;
class Member{
	String name;
	int age;
	long phoneno;
	String address;
	int salary;
	public void printDetails() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Phone Number: " + phoneno);
		System.out.println("Address: " + address);
		System.out.println("Salary: " + salary);
		
	}
}
class Employee extends Member{
	String specialization;
}
class Manager extends Member{
	String department;
}
public class HierarchialInhPg1 {

	public static void main(String[] args) {
		Employee e = new Employee();
		e.name="Ammu";
		e.age =25;
		e.phoneno =9876551114L;
		e.address ="Kochi";
		e.salary=30000;
		e.specialization="Testing";
		System.out.println("Employee Details");
		e.printDetails();
	System.out.println("Specialization: "+ e.specialization);	
	
	Manager m = new Manager();
	m.name="Anu";
	m.age =35;
	m.phoneno =9876551234L;
	m.address ="Kottayam";
	m.salary=50000;
	m.department="HR";
	System.out.println("\nManager Details");
	m.printDetails();
System.out.println("Department: "+ m.department);	

		}

}
