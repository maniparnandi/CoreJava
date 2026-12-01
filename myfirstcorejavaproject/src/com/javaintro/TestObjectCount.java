package com.javaintro;

public class TestObjectCount{
	
	static int count=0;
	{
		count++;
	}
	public static void main(String[] args) {
		TestObjectCount s1=new TestObjectCount();
		TestObjectCount s2=new TestObjectCount();
		TestObjectCount s3=new TestObjectCount();
		TestObjectCount s4=new TestObjectCount();
		System.out.println("count:"+count);
	}

}
