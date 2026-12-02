package basicpkg;

import java.util.Scanner;

public class MarksArrayScPblm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.println("Enter the size of array : ");
int arraySize=sc.nextInt();
int[] marks= new int[arraySize];
System.out.println("Enter array elements : ");
for(int i=0;i<arraySize;i++) {
	marks[i] = sc.nextInt();
}
System.out.println("Entered numbers : ");
for (int i=0;i<arraySize;i++) {
	System.out.println(marks[i]);
}
sc.close();
	}

}
