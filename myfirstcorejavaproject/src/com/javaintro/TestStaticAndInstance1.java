package com.javaintro;

public class TestStaticAndInstance1 {
	static {
		System.out.println("static");
	}
	{
		System.out.println("instance");
	}

	public static void main(String[] args) {
		TestStaticAndInstance1 t1 = new TestStaticAndInstance1();
		TestStaticAndInstance1 t22 = new TestStaticAndInstance1();
		TestStaticAndInstance1 t3 = new TestStaticAndInstance1();
		System.out.println("hiiii");
	}

}
//1static ,1instance 3objects