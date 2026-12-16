package com.javafundamentals.methods;

import java.util.Scanner;

//With return type+ with parameters
//Write a program for tiny  POC related to Bank Account Transactions...
public class TestMethods7 {
	static double balance = 100000.00;

	void main(String[] args) {
		System.out.println("main method started");
		System.out.println("Mani's Banking");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter how much amount you want to deposit");
		double dp = sc.nextDouble();
		balance = deposit(dp);
		System.out.println("After deposit your balance is" + balance);

		System.out.println("Enter how much amount you want to withdraw");
		double wa = sc.nextDouble();
		withdraw(wa);
		System.out.println("After withdraw your balance is" + balance);

		// check Balance
		checkBalance();

		System.out.println("main method ended");
	}

	double withdraw(double wAmount) {
		if (wAmount <= balance) {
			balance = balance - wAmount;
		} else {
			System.out.println("Insufficient balance");
		}
		return balance;
	}

	double deposit(double dAmount) {
		if (dAmount >= 100) {
			balance = balance + dAmount;
		} else {
			System.out.println("Currently we are not accepting big amounts");
		}
		return balance;
	}

	void checkBalance() {
		System.out.println("Your current balance is" + balance);
		System.out.println("Thanks for visiting");
	}

}
