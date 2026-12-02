package controlstructurespkg;

import java.util.Scanner;

public class ArmstrongScPblm {

	public static void main(String[] args) {
		// scanner objectname
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();//153
		int original = n;//store original no.,we need it to compare
		int sum=0;//start sum at zero
		while(n>0) {//as long as n>0 loop continues
			int rem = n % 10;//153%10,15%10,1%10
			sum =sum +(rem * rem * rem);//0+3*3*3==27,27+125,152+1*1*1
			n=n/10;//153/10,15/10
			
		}
		if (sum == original)//compare
			System.out.println("Armstrong number");
		else
			System.out.println(" not an amstrong number");
         sc.close();
	}

}
