package oopspkg;

public class EncapsulationPgm {
private int stdId;
private String stName;
private int stAge;
//right click select source to getter and setter
public int getStdId() {
	return stdId;
}

public void setStdId(int stdId) {
	this.stdId = stdId;
}

public String getStName() {
	return stName;
}

public void setStName(String stName) {
	this.stName = stName;
	}

public int getStAge() {
	return stAge;
}

public void setStAge(int stAge) {
	this.stAge = stAge;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EncapsulationPgm ob = new EncapsulationPgm();
		ob.setStdId(101);
		System.out.println(ob.getStdId());
	}

}
