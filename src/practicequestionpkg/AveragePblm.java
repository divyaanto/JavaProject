package practicequestionpkg;

import java.util.Scanner;

public class AveragePblm {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int sum = 0;
		
		System.out.print("Enter 10 integers : ");
		for(int i=1;i<=10;i++) {
			int num = sc.nextInt();
			sum = sum + num;//0+1,1+2,3+3,6+4,num is what we entering
		}
		double average = sum/10.0 ;
		System.out.println("Average = " + average);
		sc.close();

	}

}
