package practicequestionpkg;

import java.util.Scanner;

public class NumCountPblm {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int positive=0;
		int negative=0;
		int zero=0;
		char option ='y';//string option ="yes";while(option.equals("yes"))
		while (option == 'y') {//continues till we write y
			System.out.println("Enter a number : ");
			int num=sc.nextInt();
			if(num>0) {positive++;
			}else if(num< 0){
				negative++;
			}else {
				zero++;
			}
			System.out.println("Do you want to continue? (y/n)");
			option=sc.next().charAt(0);//take users input,take its first char and store it,if string used then option=sc.next()
		}
     System.out.println("Positive numbers = " + positive);
     System.out.println("Negative numbers = " + negative);
     System.out.println("Zeros = " + zero);
	sc.close();


	}

}
