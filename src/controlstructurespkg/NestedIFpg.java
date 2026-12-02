package controlstructurespkg;

public class NestedIFpg {

	public static void main(String[] args) {
		int age=25,weight=65;
if(age>=18)
{if (weight>=50)
	{System.out.println("eligible for blood donation");}
else{System.out.println("not eligible:under weight");}}
else {System.out.println("not eligible : minor");}
	}

}
