package com.javafundamentals.methods;

import java.util.Scanner;

//3.Method with return type+no parameters
//Write a program to print Total Salary of Employee
public class TestMethods5 {
	Scanner sc = new Scanner(System.in);
	{
		System.out.println("Hello Instance");
	}

	void main(String[] args) {
		System.out.println("main method started");
		TestMethods5 t = new TestMethods5();

		double basic = basicSalary();
		double hra = hra();
		double lta = lta();
		double spa = specialAllowance();
		double mea = mealAllowances();
		double pf = pf();
		double gt = gratuity();

		System.out.println("Total compensation:" + (basic + hra + lta + spa + mea + pf + gt));
		System.out.println("main method ended");

	}

	double basicSalary() {
		double bs = 0;
		System.out.println("Enter your basic Salary");
		bs = sc.nextDouble();
		return bs;
	}

	double hra() {
		System.out.println("Enter HRA :");
		double hra = sc.nextDouble();
		return hra;
	}

	double lta() {
		System.out.println("Eter LTA");
		return sc.nextDouble();
	}

	double specialAllowance() {
		System.out.println("Enter Special Allowance: ");
		double sa = sc.nextDouble();
		return sa;
	}

	double mealAllowances() {
		System.out.println("Enter Meal allowances:");
		double ma = sc.nextDouble();
		return ma;
	}

	double pf() {
		System.out.println("Enter pf:");
		double pf = sc.nextDouble();
		return pf;
	}

	double gratuity() {
		System.out.println("Enter Gratuity: ");
		double gt = sc.nextDouble();
		return gt;
	}
}
