package com.exceptionhandling;

public class TestUnChEx3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		String str1 = "Manish";
		System.out.println(str1.length());
		String str2 = "null";
		System.out.println(str2.length());
		try {
			String str3 = null;
			System.out.println(str3.length());// null dot any operation is null pointer exception
		} catch (NullPointerException e) {
//			e.printStackTrace();
			System.err.println(e.getMessage());
		}
	}

}
