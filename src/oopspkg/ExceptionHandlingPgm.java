package oopspkg;

public class ExceptionHandlingPgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a=10, b=0;
			int c=a/b;
			System.out.println(c);
		}
		catch(ArithmeticException e) {//or (Exception e)
			System.out.println(e.getMessage());
		}
		System.out.println("Hello");
		try {
			//String s= null;
			String s= "Hello";
			int sLength = s.length();
			System.out.println(sLength);
		}
		catch(NullPointerException e1)
		{
			System.out.println(e1.getMessage());
		}
		System.out.println("Hi");
try {
		int ar[]= new int[2];//new datatype size
		ar[0]=10;
		ar[1]=20;
		ar[2]=30;
	}
	catch(ArrayIndexOutOfBoundsException e2) {
		System.out.println(e2.getMessage());
	}
	System.out.println("Program completed");
}
}
