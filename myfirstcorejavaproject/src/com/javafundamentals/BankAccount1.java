package com.javafundamentals;

public class BankAccount1 {
	static int balance=1000;
	void deposit(int amount) {
		balance=balance+amount;
		System.out.println("Current balance after deposit:"+balance);
	}
	void withdraw(int amount) {
		balance=balance-amount;
		System.out.println("Current balance after withdrawl:"+balance);
	}

	public static void main(String[] args) {
		BankAccount1 b=new BankAccount1();
		b.deposit(400);
		b.withdraw(300);
		
		
	}

}
