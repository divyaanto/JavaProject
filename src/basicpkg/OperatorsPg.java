package basicpkg;

public class OperatorsPg {

	public static void main(String[] args) {
		// operators
		System.out.println(5+9+"L"+25+30);//14L2530
		//arithmetic operators-+,-,/,*,%modulus
		int a=40,b=20;
		System.out.println(40+20);
		System.out.println("value of a+b="+(a+b));
		System.out.println("value of a-b="+(a-b));
		System.out.println("value of a*b="+(a*b));
		System.out.println("value of a/b="+(a/b));
		System.out.println("value of a%b="+(a%b));
		//relational operators ==,<,>,>=,<=,!=
		System.out.println("values of a==b:"+(a==b));//false,values in a and b are equal or not
		System.out.println("values of a<b:"+(a<b));
		System.out.println("values of a>b:"+(a>b));
		System.out.println("values of a>=b:"+(a>=b));
		System.out.println("values of a<=b:"+(a<=b));
		System.out.println("values of a!=b:"+(a!=b));//check a not equal to b
		//assignment operators
		int c=a;//40,value of a assigned to c
		System.out.println(c);
		System.out.println("values of a+=b:"+(a+=b));//a=a+b=60
		System.out.println("values of a-=b:"+(a-=b));//a=a-b=60-20=40
		System.out.println("values of a*=b:"+(a*=b));//40*20
		System.out.println("values of a/=b:"+(a/=b));//800/20
		//logical operators and,or,not//&&,||,!, 1 is true,0 is false
		//A   B   A&&B   A||B   !A  !B
		//1   1    1      1      0   0
		//1   0    0      1      0   1
		//0   1    0      1      1   0
		//0   0    0      0      1   1
		String userName="abc";
		String passWord="abc123";
		System.out.println(userName=="abcd" && passWord=="abc123");
		System.out.println(userName=="abcd" || passWord=="abc123");
		System.out.println(!(userName=="abcd"));
		//unary operatos ++ increment by 1,-- decrement by 1
		int x=5;
	    System.out.println(x++);//postincrement by 1 ans 5
	    System.out.println(x);//6
	    System.out.println(x--);//post decrement by 1 ans 6
	    System.out.println(x);//5
	    System.out.println(++x);//6
	    System.out.println(--x);//5
	    //ternary operator
	    //variable name=condition? "exp1":"exp2"
	    int c1=10,c2=20;
	    String s=c1>c2?"c1 is greater":"c2 is greater";
	    System.out.println(s);

		

	}

}
