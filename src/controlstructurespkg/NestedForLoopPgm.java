package controlstructurespkg;

public class NestedForLoopPgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for (int i=1;i<=3;i++)//outer for loop,this controls row
		{
			for(int j=1;j<=3;j++)//inner forloop,this controls stars
			{
				System.out.print("* ");//no ln here,*** keeps on same row
			}
			
			System.out.println();//this moves cursor to next line,then outer loop start next row
		}
			

	}

}
