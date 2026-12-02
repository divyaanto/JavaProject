package basicpkg;

import java.util.Scanner;

public class PalindromeScStringPg {

	public static void main(String[] args) {
		// malayalam
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s = sc.next();
		int length = s.length();
		//space should not be their btw  ""
		String rev="";
		for(int i=length-1;i>=0;i--)
		{
		 rev=rev+s.charAt(i);
		}
		
		if(s.equals(rev)) 
		{
			System.out.println("Entered string is a palindrome");
		}
		else 
		{
			System.out.println("Entered string is not a palindrome");
		}
		sc.close();
	}

}
