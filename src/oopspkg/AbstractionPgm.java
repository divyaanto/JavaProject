package oopspkg;
abstract class car{
	abstract public void speed();//no implementation here
	abstract public void mileage();
}
class kia extends car{
	@Override
	public void speed() {
		System.out.println("kia speed");
	}
	@Override
	public void mileage() {
		System.out.println("kia mileage");
	}
}
class honda extends car{
	@Override
	public void speed() {
		System.out.println("honda speed");
	}
	@Override
	public void mileage()
	{
		System.out.println("honda mileage");
	}
}
public class AbstractionPgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		kia ob = new kia();//we cant write abstract class or interface after new
		ob.speed();
		ob.mileage();
		honda obb = new honda();
		obb.speed();
		obb.mileage();

	}

}
