package oopspkg;
class Animal{
	public void eatMethod() {
		System.out.println("Eat Method");
	}
	public void sleepMethod() {
		System.out.println("Sleep Method");
}
}
class Lion extends Animal{
	public void lionMethod() {
		System.out.println("Lion Properties");
	}
}
class Tiger extends Animal{
	public void tigerMethod() {
		System.out.println("Tiger Method");
	}
}

public class HierarchialInheritancePg {

	public static void main(String[] args) {
	//2 objects created	
Lion ob = new Lion();
ob.eatMethod();
ob.lionMethod();
Tiger ob1 = new Tiger();
ob1.eatMethod();
ob1.tigerMethod();
	}
}

