package com.javafundamentals.methods;

import java.util.Scanner;

//2.Method with no return type + with parameters
//Write a program to calcuate the values based on input
public class TestMethods2 {
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		System.out.println("Enter b number");
		int b = sc.nextInt();
		addition(a, b);
		subtraction(a, b);
		multiplication(a, b);
		modulus(a, b);
		divide(a, b);
		System.out.println("main method ended");
	}

	static void addition(int a, int b) {
		System.out.println("Addition of" + " " + a + "+" + b + "=" + (a + b));
	}

	static void subtraction(int a, int b) {
		System.out.println("Difference of" + " " + a + "-" + b + "=" + (a - b));
	}

	static void multiplication(int a, int b) {
		System.out.println("Product of" + " " + a + "*" + b + "=" + (a * b));
	}

	static void modulus(int a, int b) {
		System.out.println("Remainder of" + " " + a + "%" + b + "=" + (a % b));
	}

	static void divide(int a, int b) {
		System.out.println("Quotient of" + " " + a + "/" + b + "=" + (a / b));
	}

}
