package practicequestionpkg;

import java.util.Scanner;

public class DigitReversedPblm {

	public static void main(String[] args) {
		// reverse number 12345
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n= sc.nextInt();//take input 12345
		int reverse=0;//start reverse from zero
		while (n>0) {
			int rem=n%10;//5,4,3,2,1%10=1
			reverse=reverse * 10 + rem;//5,54,543,5432,54321
			n=n/10;//1234,123,12,1
		}
		System.out.println("Reversed number of 12345 is : " + reverse);
		sc.close();


	}

}
