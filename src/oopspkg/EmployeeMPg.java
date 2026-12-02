package oopspkg;

public class EmployeeMPg {
	int empId;
	String empName;
	String empDesign;
	void displaydetails() {
	System.out.println("employee Id: " + empId);
	System.out.println("employee Name: " + empName);
	System.out.println("employee Designation: " + empDesign);
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
EmployeeMPg emp1 = new EmployeeMPg();
emp1.empId=101;
emp1.empName="Arya";
emp1.empDesign="Software Tester";
EmployeeMPg emp2 = new EmployeeMPg();
emp2.empId=102;
emp2.empName="Anu";
emp2.empDesign="Developer";
emp1.displaydetails();
emp2.displaydetails();
	}

}
