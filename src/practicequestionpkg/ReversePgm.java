package practicequestionpkg;

import java.util.Scanner;

public class ReversePgm {
public static void main(String[]arg) {
	Scanner sc= new Scanner(System.in);
	System.out.println("enter a number");
	int rev=0;
	int num=sc.nextInt();
	while(num>0) {
		int rem=num%10;
		rev=rev*10+rem;
		num=num/10;
	}
	System.out.println("reverse number is:" + rev);
	sc.close();
}
}
