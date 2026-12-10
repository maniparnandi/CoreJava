package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChEx1 {
	//Whenever, we use only try then will get CE.
	//Syntax error, insert "Finally" to complete TryStatement
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter a number");
			int a = sc.nextInt();
			System.out.println("Enter b number");
			int b = sc.nextInt();
			System.out.println(a / b);
		} catch (ArithmeticException e) {
			System.err.println("in catch of AE");
			e.printStackTrace();
		} catch (InputMismatchException e) {
			System.out.println("in catch of IME");
			e.printStackTrace();
		}
		System.out.println("Hello !!");
		System.out.println("Have a Good day   !!");

	}
}
