package com.exceptionhandling;

public class TestTryCatchFinally3 {

	public static void main(String[] args) {
		try {
			System.out.println("in try!");
			System.out.println(10 / 2);
         	///	return;
         	System.exit(0);//This is the way you can stop executing finally block. exit() will
         	//Initiates the Runtime##shutdown shutdown sequence of the Java Virtual Machine.
         	
		} catch (Exception e) {
			System.out.println("in catch");
			System.out.println(e.getMessage());
		} finally {
			System.out.println("in finally");
		}
	}

}		////System.exit() dominates the finally block
       ////finally block will dominate return
