package com.javaintro;

public class CountOfObjects {
	static int count=0;
	{
		count++;
	}
	public static void main(String[] args) {
		CountOfObjects o1=new CountOfObjects();
		CountOfObjects o2=new CountOfObjects();
		CountOfObjects o3=new CountOfObjects();
		System.out.println("Count of Objects: "+count);
		

	}

}
