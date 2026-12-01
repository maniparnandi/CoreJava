package com.javafundamentals;

public class MethodDemo1 {

	public static void main(String[] args) {
		System.out.println("hello");
		MethodDemo1 s=new MethodDemo1();
		s.add(1, 2);
		
	}
	public void add(int a,int b) {
		int sum=a+b;
		System.out.println("sum:"+sum);
		subt(sum,b);


	}
	void subt(int a,int b) {
		int subt=a-b;
		System.out.println("subt:"+subt);
		mul(subt,a);

	}
	void mul(int a,int b) {
		int res=a*b;
		System.out.println("res:"+res);
		div(res,a);
	}
	void div(int a,int b) {
		int div=a/b;
		System.out.println("div:"+div);

	}
}

