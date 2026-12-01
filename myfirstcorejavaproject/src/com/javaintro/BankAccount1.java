package com.javaintro;

public class BankAccount1 {
	int accountNumber=accountNumberGenerator;
	String accountHolderName;
	double balance;
	static int accountNumberGenerator=123456788;
	{
		accountNumberGenerator++;
	}
	public static void main(String[] args) {	
		BankAccount1 b1=new BankAccount1();
		BankAccount1 b2=new BankAccount1();
		BankAccount1 b3=new BankAccount1();
		BankAccount1 b4=new BankAccount1();
		b1.accountHolderName="A";
		b2.accountHolderName="B";
		b3.accountHolderName="C";
		b1.balance=1000;
		b2.balance= 2000;
		b3.balance= 3000;
		System.out.println("Current Balance:"+b1.balance);
		System.out.println("Account Number:"+b2.accountNumber);
		System.out.println("Account Holder Name"+b2.accountHolderName);
		System.out.println("Current Balance:"+b2.balance);
		System.out.println("Account Number:"+b3.accountNumber);
		System.out.println("Account Holder Name"+b3.accountHolderName);
		System.out.println("Current Balance:"+b3.balance);
	}

}
