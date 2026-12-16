package com.javafundamentals.methods;

public class TestMethods1 {
//1.Method with no return type + no parameters
	public static void main(String[] args) {
		System.out.println("main method started");
		TestMethods1 t = new TestMethods1();

		// calling the methods
		TestMethods1.welcome();
		t.hello();

		System.out.println("main method ended");
	}

	public static void welcome() {
		System.out.println("Welcome");
	}

	public void hello() {
		System.out.println("Hello!! Good Morning!!!");
	}

}
