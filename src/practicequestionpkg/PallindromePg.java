package practicequestionpkg;

import java.util.Scanner;

public class PallindromePg {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter string:");
		
				String rev="";
				String s= sc.nextLine();
				for(int i=s.length()-1;i>=0;i--) {
					rev=rev+s.charAt(i);
				}
					if(s.equals(rev)) {
						System.out.println("palli");
					}
					else {
						System.out.println("no palli");
					}
					sc.close();
				}

	}


