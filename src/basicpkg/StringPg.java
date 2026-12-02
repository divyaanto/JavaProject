package basicpkg;

public class StringPg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		String s1="Aug batch";
		String s2="hello";
		System.out.println(s+s1);
		//concact()
		System.out.println(s.concat(s1));
		//equals()
		System.out.println(s.equals(s2));
		//IgnoreCase
		System.out.println(s.equalsIgnoreCase(s2));
		//toUpperCase toLowerCase
		System.out.println(s2.toUpperCase());
		System.out.println(s.toLowerCase());
		//length
		System.out.println(s.length());
		//contains
		System.out.println(s1.contains(s));
		//trim remove apace
		String s3="                 hi";
		System.out.println(s3);
		System.out.println(s3.trim());
		//replace
		String s4="Hello world";
		System.out.println(s4.replace("Hello", "Hi"));
		//startsWith endsWith
		System.out.println(s4.startsWith("Hello"));
		System.out.println(s4.endsWith("world"));
		
		//toCharArray
		char[] cArray=s4.toCharArray();//H e l l o W o r l d
		//for each loop
		for(char temp :cArray) {
			System.out.println(temp);
			
			
		//split
		String greet = "Welcome to Luminar";
		String[] grt = greet.split("");//split sentence wherever their is space,grt is array name
		for (String t:grt) {
			System.out.println(t);
		}
		//vowel count
		
		
				
			}
		}
		

	}


