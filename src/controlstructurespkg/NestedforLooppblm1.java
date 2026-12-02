package controlstructurespkg;

public class NestedforLooppblm1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1;//starts from 1,controls actual num being printed
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++)
			{
				System.out.print(n +" ");
				n++;//number continous from previous row stopped
			}
			System.out.println();
		}

	}

}
