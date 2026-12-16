package com.javafundamentals.methods;

//Write a program to print about yourself with methods includes parameters
public class TestMethods3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		getAgeInfo(22);
		getFullName("Mani Sharma");
		weightInfo(58.5);
		heightInfo(5.2F);
		sscmarks(80,61,70,66,75,85);
		genInfo('M');
		add(10,20);
		
		System.out.println("main method ended");
	}

	       static void getAgeInfo(int age) {
		System.out.println("Age:"+age);
		
	}

		  static void getFullName(String name) {
		System.out.println("Full name is:"+name);
		
	}

		 static void weightInfo(double weight) {
		System.out.println("Weight: "+weight);
		
	}

		static void heightInfo(float height) {
		System.out.println("Height: "+height);
		
	}
	   static void sscmarks(int tel, int hin, int eng, int math, int sci, int soc) {
		System.out.println("Total marks:"+(tel+hin+eng+math+sci+soc));
	}

	  static void genInfo(char c) {
		System.out.println("Gender info "+ c);
		
	}

	 static void add(int a, int b) {
		System.out.println("sum:"+(a+b));
	}
	

}
