package basicpkg;

public class SwapNumbers {

	public static void main(String[] args) {
		// a=40,b=30 swap values
		int a=40,b=30;
		a=a+b;//70
		b=a-b;
		a=a-b;
		System.out.println("a="+a);
		System.out.println("b="+b);
		//using temporary variable
		int A=40,B=30;
		int temp=A;// temp gets 40
		A=B;//A becomes 30
		B=temp;//B becomes 40
		System.out.println("A="+A);
		System.out.println("B="+B);

	}

}
