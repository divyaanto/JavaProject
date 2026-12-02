package practicequestionpkg;

import java.util.Scanner;

public class Armstgpblm {

	public static void main(String[] args) {
		// 153
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		int original = n;
		int sum=0;
		while(n>0) {
			int rem = n % 10;
			sum =sum +(rem * rem * rem);
			n=n/10;
			
		}
		if (sum == original)
			System.out.println("Entered number is an Armstrong number");
		else
			System.out.println(" Entered number is not an amstrong number");
         sc.close();
	}
	}


