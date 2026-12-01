package com.javaintro;

public class Nullify {
	//Out of Scope
	//method scope
	void test() {
		Nullify n4=new Nullify();
		//after method execution n5 becomes eligible for gc
	}

	public static void main(String[] args) {
		//nullifying reference
		Nullify n1=new Nullify();
		n1=null;
		//Reassigning Reference
		Nullify n2=new Nullify();
		Nullify n3=new Nullify();
		n3=n2;
		//first object is eligible for gc
		//*******************************
		//Out of Scope
		//Block scope
		//Instance block 
		{
			Nullify n5=new Nullify();
			//after block execution n5 becomes eligible for gc
			//No reachable references = Object eligible for Garbage Collection.
		}
		//anonymous objects
		new Nullify().test();
		//obj is eligible for gc





	}

}
