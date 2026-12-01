package com.javaintro;

public class Loader {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("Method started");
		Class.forName("java.lang.System");
		Class.forName("java.lang.String");
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Method ended");
	}

}
