package practicequestionpkg;

import java.util.Scanner;

public class FibonacciPblm {

	public static void main(String[] args) {
		// 10 terms,each no. is obtained by adding the previous two no.
		Scanner sc = new Scanner(System.in);
		
		int a=0;
		int b=1;
		int c;
		System.out.println("Enter the number of terms : ");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			System.out.print(a + " ");//keeps no on same line
			c=a+b;
			a=b;
			b=c;
		}
		sc.close();

	}

}
