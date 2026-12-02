package controlstructurespkg;

public class NestedforLoopPblm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {//controls number of rows
			for(int j=1;j<=i;j++)//controls how many numbers printed in each row
			{
				System.out.print(j+" ");//prints number on same row
			}
			System.out.println();//moves to next row
				
		}

	}
	
}

