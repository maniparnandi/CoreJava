package com.exceptionhandling;

public class TestUnChEx6 {

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			int a = 100;
			int b = 2;// 0
			int c = a / b;
			//if we get problem at specified place in try it won't reach next part of code in try
			String str = "Java is simple";
			System.out.println(str.charAt(c)); // if c=5 ->i //if c=50 then -> Index 50 out of bounds for length 14
		} catch (StringIndexOutOfBoundsException ie) {
			System.out.println(ie.getMessage());
		} catch (ArithmeticException ae) {
			System.out.println(ae.getMessage());
		}
		System.out.println("main ended");
	}

}
