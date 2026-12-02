package oopspkg;
interface BikeAcceleration{
	public void bikAcc();
	
}
interface Bike extends BikeAcceleration {//interface to interface use extends
	public void wheels();
	//bikeAcc
	}

class Yamaha implements Bike{//interface to class implement used
	@Override
	public void bikAcc() {
		System.out.println("speed");
	}
	@Override
	public void wheels()
	{
		System.out.println(" mileage");
	}
}
public class InterfacePgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike ob = new Yamaha();//cannot create object of interface
		ob.bikAcc();
		ob.wheels();

	}

}
