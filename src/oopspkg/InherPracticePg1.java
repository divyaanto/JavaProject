package oopspkg;
class TVRemote{
	public void volumUp() {
		System.out.println("Volume increased");
	}
}
class SmartTVRemote extends TVRemote{
	public void openHotstar() {
		System.out.println("Hotstar opened");
	}
}
class TV extends SmartTVRemote{
	public void turnOnTV() {
		System.out.println("TV turned on");
	}
}

public class InherPracticePg1 {//multilevel

	public static void main(String[] args) {
		TV t = new TV();
		t.volumUp();
		t.openHotstar();
		t.turnOnTV();

	}

}
