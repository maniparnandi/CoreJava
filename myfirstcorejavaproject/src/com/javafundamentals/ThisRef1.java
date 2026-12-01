package com.javafundamentals;

public class ThisRef1 {
	String name;
	int id;
	double sal;
	ThisRef1(String name,int id,double sal){
		this.name=name;
		this.id=id;
		this.sal=sal;
	}
	public static void main(String[] args) {
		ThisRef1 t1=new ThisRef1("mani",5,50000);
		System.out.println(t1.name);
		System.out.println(t1.id);
		System.out.println(t1.sal);
		
		
	}
}
