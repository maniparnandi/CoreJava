package com.exceptionhandling;

public class TestUnChEx2 {

	public static void main(String[] args) {
		System.out.println("main started");
		try {
			System.out.println("in try");
			System.out.println(10 / 0);// AE
//			System.out.println(10.5 / 0);// Infinity
//			System.out.println(10 / 5 / 0.0);// Infinity
//			System.out.println(10 / 0.0);// Infinity
//			System.out.println(0.0 / 0.0);// NaN
//			System.out.println(0 / 0.0);// NaN
//			System.out.println(0 / 0);// AE
//			System.out.println(0.0 / 10);// 0.0
		} catch (ArithmeticException e) {
			System.err.println("in catch");
//			System.out.println(e.getMessage());//Description   //  /by zero		
//			System.out.println(e.toString());//Name+Description
//			e.printStackTrace();//Name+Description+Location
//			System.out.println(e);//Name+Description
		}
	}

}
