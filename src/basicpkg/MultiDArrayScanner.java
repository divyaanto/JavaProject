package basicpkg;

import java.util.Scanner;

public class MultiDArrayScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row size : ");
		int rowSize=sc.nextInt();
		System.out.println("Enter column size : ");
		int columnSize=sc.nextInt();
		
		
		int[][]marks=new int[rowSize][columnSize];
		System.out.println("Enter the numbers  : ");
		for (int i=0;i<rowSize;i++) {
			for(int j=0;j<columnSize;j++) {
				marks[i][j]=sc.nextInt();
			}
		}
		System.out.println("The numbers are : ");
		for(int i=0;i<rowSize;i++) {
			for(int j=0;j<columnSize;j++) {
				System.out.print(marks[i][j] + "  ");
			}
			System.out.println();
			sc.close();
		}

	}

}
