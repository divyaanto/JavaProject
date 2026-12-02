package oopspkg;
class Parentt{
	public void job()
	{
		System.out.println("doctors");
	}
	public void edu()
	{
		System.out.println("Md");
	}
}
class Son extends Parentt{
	//select from source overide
	@Override
	public void job() {
		System.out.println("Engineer");
		super.job();
	}
	@Override
	public void edu() {
		System.out.println("Btech");
		super.edu();
	}
}

public class PolymorphismOverridingSuperKeyPgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son ob = new Son();
		ob.job();
		ob.edu();

	}

}
