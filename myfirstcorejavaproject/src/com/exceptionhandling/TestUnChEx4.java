package com.exceptionhandling;

import java.util.Scanner;

public class TestUnChEx4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a = sc.nextInt();
		System.out.println("Enter another number:");
		int b = sc.nextInt();
		String name = "Java";
		try {
			System.out.println("in try");
			System.out.println(a / b);
			System.out.println(name.length());
			///If we write catch(Exception e) it gives compiler error as unreachable catch blocks
		} catch (ArithmeticException ar) {
			System.out.println("in catch of AE");
		} catch (NullPointerException ne) {
			System.out.println("in catch of NE");
		}
		//catch(ArithmeticException | NullPointerException ne) {  }
	}

}
////We can also write multiple exceptions in single catch block using |  catch(ArithmeticException e | NullPointerException ne)
