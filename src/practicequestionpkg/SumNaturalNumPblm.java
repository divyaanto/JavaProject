package practicequestionpkg;

public class SumNaturalNumPblm {

	public static void main(String[] args) {
		
		int sum=0;
		for(int i=1;i<=10;i++) {
			sum=sum + i;//0+1,1+2,now the answers are the rhs sum
		}
		System.out.println("Sum of first 10 natural numbers = " + sum);

	}

}
