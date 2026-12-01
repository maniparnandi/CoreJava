package com.javaintro;

public class TestStudentInfo {
	static String collegeName;
	String studentName;
	int studentId;
	int studentMarks;

	public static void main(String[] args) {
		collegeName = "Ram ITS";
		TestStudentInfo s1 = new TestStudentInfo();
		s1.studentId = 1;
		s1.studentMarks = 98;
		s1.studentName = "Surya";
		System.out.println(s1.studentId);
		System.out.println(s1.studentName);
		System.out.println(s1.studentMarks);
		System.out.println(collegeName);
	}

}
