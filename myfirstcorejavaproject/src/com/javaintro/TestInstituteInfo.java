package com.javaintro;

public class TestInstituteInfo {
	static String trainerName1 = "Mr.Srikanth";
	static String trainerName2 = "Mr.Vishwanath";
	String ename;
	int eid;
	String edesignation;

	public static void main(String[] args) {
		TestInstituteInfo e1 = new TestInstituteInfo();
		TestInstituteInfo e2 = new TestInstituteInfo();
		TestInstituteInfo e3 = new TestInstituteInfo();
		TestInstituteInfo e4 = new TestInstituteInfo();
		TestInstituteInfo e5 = new TestInstituteInfo();
		e1.ename = "hari";
		e2.ename = "mani";
		e3.ename = "surya";
		e4.ename = "kiran";
		e5.ename = "vishwa";
		e1.eid = 1;
		e2.eid = 2;
		e3.eid = 3;
		e4.eid = 4;
		e5.eid = 5;
		e1.edesignation = "Manager";
		e2.edesignation = "WOrker";
		e3.edesignation = "Security ";
		e4.edesignation = "Guard";
		e5.edesignation = "Attender";
		System.out.println("Employee 1 Details");
		System.out.println(e1.ename);
		System.out.println(e1.eid);
		System.out.println(e1.edesignation);
		System.out.println(trainerName1);
		System.out.println(trainerName2);
		System.out.println("Employee 2 Details");
		System.out.println(e2.ename);
		System.out.println(e2.eid);
		System.out.println(e2.edesignation);
		System.out.println(trainerName1);
		System.out.println(trainerName2);
		System.out.println("Employee 3 Details");
		System.out.println(e3.ename);
		System.out.println(e3.eid);
		System.out.println(e3.edesignation);
		System.out.println(trainerName1);
		System.out.println(trainerName2);
		System.out.println("Employee 4 Details");
		System.out.println(e4.ename);
		System.out.println(e4.eid);
		System.out.println(e4.edesignation);
		System.out.println(trainerName1);
		System.out.println(trainerName2);
		System.out.println("Employee 5 Details");
		System.out.println(e5.ename);
		System.out.println(e5.eid);
		System.out.println(e5.edesignation);
		System.out.println(trainerName1);
		System.out.println(trainerName2);
	}

}
