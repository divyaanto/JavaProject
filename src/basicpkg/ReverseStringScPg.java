package basicpkg;

import java.util.Scanner;

public class ReverseStringScPg {

	public static void main(String[] args) {
		// hello
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s = sc.nextLine();
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
		 rev = rev+ s.charAt(i);
		}
		System.out.println("Reversed string= " + rev);
		sc.close();

	}

}
