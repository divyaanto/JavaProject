package oopspkg;

import oopspkg.MethodPg;

public class MethodPg {
//method without returntype and no parameters
	public void add() {//add() is method here
		int a=10;
		int b=20;
		int sum = a+b;
		System.out.println(sum);
	}
	//method with returntype and no parameter
	public int sub() {
		int a=20;
		int b=10;
		int sub = a-b;
		return sub ;
	}
	//method without returntype and with parameters
	public void mul(int a ,int b)
	{
		int c=a*b;
		System.out.println(c);
	}
	//with returntype and with parameter
	public int div(int a,int b) {
		return a/b;
	}

	public static void main(String[] args) {
		//classname obj= new classname();
		MethodPg obj= new MethodPg();
		obj.add();
		
		//int result=obj.sub();
		//System.out.println(result);
		System.out.println(obj.sub());
		
		obj.mul(100, 50);
		obj.mul(30, 30);
		
		System.out.println(obj.div(20,5 ));


	}
	

}
