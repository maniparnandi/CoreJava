package com.javaintro;

public class TestMovieInfo {
	static String theatreName = "Asian";
	static String location = "Hyd";
	String movieName;
	int movieBudget;
	String releaseDate;

	public static void main(String[] args) {

		TestMovieInfo m1 = new TestMovieInfo();
		TestMovieInfo m2 = new TestMovieInfo();
		TestMovieInfo m3 = new TestMovieInfo();
		TestMovieInfo m4 = new TestMovieInfo();
		TestMovieInfo m5 = new TestMovieInfo();
		// m1 objects
		m1.movieName = "aa";
		m1.movieBudget = 10000;
		m1.releaseDate = "7 dec";
		// m2 objects
		m2.movieName = "bb";
		m2.movieBudget = 5000;
		m2.releaseDate = "5 dec";
		// m3 objects
		m3.movieName = "cc";
		m3.movieBudget = 20000;
		m3.releaseDate = "1 dec";

		// m4 objects
		m4.movieName = "dd";
		m4.movieBudget = 30000;
		m4.releaseDate = "8 dec";
		// m5 object
		m5.movieName = "ee";
		m5.movieBudget = 40000;
		m5.releaseDate = "6 november";
		System.out.println("m1 data");
		System.out.println(m1.movieName + "   " + m1.movieBudget + "   " + m1.releaseDate);
		System.out.println("m2 data");
		System.out.println(m2.movieName + "   " + m2.movieBudget + "   " + m2.releaseDate);
		System.out.println("m3 data");
		System.out.println(m3.movieName + "   " + m3.movieBudget + "   " + m3.releaseDate);
		System.out.println("m4 data");
		System.out.println(m4.movieName + "   " + m4.movieBudget + "   " + m4.releaseDate);
		System.out.println("m5 data");
		System.out.println(m5.movieName + "   " + m5.movieBudget + "   " + m5.releaseDate);
	}

}
