package oopspkg;
class BasicAnimal{
	public void eat() {
		System.out.println("Animal is eating");
	}
	public void sleep() {
		System.out.println("Animal is sleeping");
	}
}
class Monkey extends BasicAnimal{
	public void jump() {
		System.out.println("Monkey is jumping");
	}
	public void bite() {
		System.out.println("Monkey is biting");
	}
}
class Human extends Monkey{
	void speak() {
		System.out.println("Human is speaking");
	}
}
public class InherPracticePg {//multiple level

	public static void main(String[] args) {
		Human h = new Human();
		h.eat();
		h.sleep();
		h.jump();
		h.bite();
		h.speak();

	}

}
