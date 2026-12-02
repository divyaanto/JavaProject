package controlstructurespkg;

import java.util.Scanner;

public class ReverseNumSCPblm {

	public static void main(String[] args) {
		// 3456
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n= sc.nextInt();//take input 3456
		int reverse=0;//start reverse from zero
		while (n>0) {
			int rem=n%10;
			reverse=reverse * 10 + rem;//0*10+6=6
			n=n/10;//3456/10=345,then345%10,6*10+5=65//345/10=34,34%10,65*10+4=654
		}
		System.out.println("Reversed number is : " + reverse);
		sc.close();

	}

}
