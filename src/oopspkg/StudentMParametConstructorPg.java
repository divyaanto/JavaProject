package oopspkg;

public class StudentMParametConstructorPg {
	int stId;//instance variable outside methods & constructor
	String stName;
	StudentMParametConstructorPg(int stId,String stName){//constructor initializes an object when its created,parameters r variables inside constructor
		this.stId = stId;//refers to current object
		this.stName = stName;
	}//method
	public void display() {
		System.out.println("student ID : "+ stId);
		System.out.println("student Name : "+ stName);
		}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentMParametConstructorPg s1 = new StudentMParametConstructorPg(101,"Anu");//object creation statement,argument is actual values passed 101,anu
		s1.display();//method call
		StudentMParametConstructorPg s2 = new StudentMParametConstructorPg(102,"Ammu");
		s2.display();//method call
	}

}
//when object created constructor got invoked,then instance variable values can initialise