package oopspkg;
class Parent{
	int age;
	public void famName() {
		System.out.println("Family Name");
	}
}
class Child extends Parent{
	public void instagram() {
		System.out.println("insta profile");
	}
}

public class InheritancePg {
	

	public static void main(String[] args) {
		// single level inheritance
		Child ob=new Child();
		ob.instagram();
		ob.famName();

	}

}
