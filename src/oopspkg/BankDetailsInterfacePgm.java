package oopspkg;

import java.util.Scanner;

interface Bank{
	public void  accountDetails();
	public void  balance();
	public void  withdraw();
	public void  deposit();
}
class SBI implements Bank{
Scanner sc = new Scanner(System.in);
int balance=100000;
int accntNum;
int withdraw;
int deposit;
String bankName="SBI";
	@Override
	public void accountDetails() {
		System.out.println("Enter your account number : ");
		accntNum=sc.nextInt();
		System.out.println("your account details: " + bankName+"Balance = " + balance);
	}

	@Override
	public void balance() {
		System.out.println("your current balance is :" + balance);//100000
		
	}

	@Override
	public void withdraw() {
		System.out.println("enter te amount of withdrawal: ");
		withdraw=sc.nextInt();//25000
		balance=balance-withdraw;//75000
		System.out.println("your final balance is : "+ balance);
	}

	@Override
	public void deposit() {
		System.out.println("enter deposit amount: ");
		deposit=sc.nextInt();//50000
		balance = balance+deposit;//125000
		System.out.println("your final balance is : "+ balance);
	}
	
}

public class BankDetailsInterfacePgm {

	public static void main(String[] args) {
 SBI ob=new SBI();
 //ob.accountDetails();
 //ob.balance();
 ob.withdraw();
ob.deposit();
	}

}
