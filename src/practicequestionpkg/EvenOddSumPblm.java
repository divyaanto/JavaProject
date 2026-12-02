package practicequestionpkg;

import java.util.Scanner;

public class EvenOddSumPblm {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int evensum = 0;//store total of even no.s
		int oddsum = 0;
		System.out.println("Enter 5 integers : ");
		for (int i=1;i<=5;i++)//how many times it should run
		{
	int num = sc.nextInt();//take a no. from keyboard and store it in num
	 if(num%2==0) {
		 evensum = evensum + num;//0+10,next no. we take 6 then 10+6
	 }
	 else {
		 oddsum = oddsum +num;
	 }
		}
		System.out.println("Sum of even numbers = " + evensum);
		System.out.println("Sum of odd numbers = " + oddsum);
		sc.close();


	}

}
