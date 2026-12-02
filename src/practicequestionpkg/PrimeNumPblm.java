package practicequestionpkg;

import java.util.Scanner;

public class PrimeNumPblm {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
	
		System.out.println("Enter a positive integer : ");
		int num = sc.nextInt();
		boolean prime = true;
		if(num<=1) {
			prime = false;
		} else {
			for(int i=2;i<num;i++) {//if num is 7 we check divisibility by 23456
				if(num%i==0) {
					prime=false;
					break;//no need to keep checking other divisibility if ans is 0
				}
			}
		}
		if(prime) {System.out.println(num + " is a prime number");

	} 
	else { 
		System.out.println(num + " is not a prime number");
	}
		sc.close();
		
	}

}
