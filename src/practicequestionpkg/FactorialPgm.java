package practicequestionpkg;

public class FactorialPgm {
	public static void main(String[]arg) {
		int fact=1;
		int num=5;
		for(int i=1;i<=num;i++) {
			fact=fact* i;
		}
		System.out.println("factorial is:" + fact);
	}
}