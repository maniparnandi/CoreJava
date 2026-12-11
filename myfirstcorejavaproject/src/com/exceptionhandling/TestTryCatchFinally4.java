package com.exceptionhandling;

public class TestTryCatchFinally4 {

	 void main(String[] args) {
		System.out.println(add());//400

	}
int add() {
	int a = 100;
	try {
		return a*2;
	}
	catch(Exception e) {
		return a*3;
	}
	finally {
		return a * 4;
	}
}
}
