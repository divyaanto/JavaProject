package oopspkg;
class Dog{
	public void dogMethod(){
		System.out.println("Dog details");
		
	}
	
}
class BabyDog extends Dog{
	public void babyMethod() {
		System.out.println("Baby dog details");
	}
}
class Pup extends BabyDog{
	public void pupMethod() {
		System.out.println("Pup details");
	}
}

public class MultiLevelInh {

	public static void main(String[] args) {
		// multilevel inheritance
Pup ob = new Pup();
ob.pupMethod();
ob.babyMethod();
ob.dogMethod();
	}

}
