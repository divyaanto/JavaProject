package oopspkg;

public class AreaMethodPg {
	
	//int stid;
	//String stname;
	//static String instName="Luminar";
	//final double pi=3.14;
	
	//no return no parameter
	public void square() {
		int a=5;
		int area = a*a;
		System.out.println("Area of square: " +(area));
	}
	//return type,no parameter
	public int rectangle() {
		int l=10;
		int b=5;
		int area=l*b;
		return area;
	}
	//no return with parameter
	public void triangle(int b, int h){
		System.out.println("Area of triangle: " +(0.5*b*h));
	}
	//return type with parameter
	public double circle(int r) {
		return 3.14*r*r;
	}
	

	public static void main(String[] args) {
		AreaMethodPg obj=new AreaMethodPg();
		obj.square();
		System.out.println("Area of rectangle: " + obj.rectangle());
		obj.triangle(10, 6);
		System.out.println("Area of circle: " + obj.circle(7));

	}

}
