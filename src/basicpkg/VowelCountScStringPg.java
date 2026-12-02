package basicpkg;

import java.util.Scanner;

public class VowelCountScStringPg {

	public static void main(String[] args) {
		// vowel count
Scanner sc = new Scanner(System.in);
System.out.println("Enter a string: ");
String s = sc.nextLine();
char[] c=s.toCharArray();
int count=0;
for(char temp : c) {
	if(temp=='a' || temp=='e'
			 || temp=='i' || temp=='o' || temp=='u' || temp=='A' || temp=='E' || temp=='I'
			 || temp=='O' || temp=='U') {
		count++;
	}
}
System.out.println("Vowel count =  " + count);
sc.close();
	}

}
