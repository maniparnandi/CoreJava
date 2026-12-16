package com.javafundamentals.methods;

import java.util.Scanner;

public class TestMethods4 {

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age");
		int age = sc.nextInt();
		
		sc.nextLine();
		System.out.println("Enter your first name");
		String fn = sc.nextLine();
		
		
		System.out.println("Enter your last name");
		String ln = sc.nextLine();
		
		System.out.println("Enter your height:");
		float height = sc.nextFloat();
		
		System.out.println("Enter your weight");
		double weight = sc.nextDouble();
		
		System.out.println("Enter your gender Info");
		char c = sc.next().charAt(0);
		
		//Call By Value
		getStudentAge(age);
		getStudentFullName(fn,ln);
		studentHeightAndWeight(height,weight);
		studentGenderInfo(c);
		
		System.out.println("main method ended");
	}

	    static void studentGenderInfo(char c) {
		System.out.println("Gender Info:"+c);
		
	}

	   static void studentHeightAndWeight(float height, double weight) {
		System.out.println("Height is: "+height);
		System.out.println("Weight is: "+weight);
	}

	  static void getStudentFullName(String fn, String ln) {
		  System.out.println("Full Name:"+fn+" "+ln);
	}

	 static void getStudentAge(int age) {
		System.out.println("Age Info: "+age);
	}
	 

}
