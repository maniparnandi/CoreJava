package com.javaintro;

public class TestObject {
	TestObject ex1 = new TestObject();

	public static void main(String[] args) {
		TestObject ex2 = new TestObject();
		System.out.println("Hello");

		//// Error:Stack Overflow
		/*
		 * JVM starts executing main(). TestObject t2 = new TestObject(); creates the
		 * first object. While creating the first object, instance variable ex1 must be
		 * initialized. TestObject t1 = new TestObject(); creates the second object.
		 * While creating the second object, its instance variable ex1 must also be
		 * initialized. Again, a third object is created This process continues
		 * infinitely.
		 */
	}

}
