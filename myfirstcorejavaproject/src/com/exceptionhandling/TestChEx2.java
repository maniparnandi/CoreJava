package com.exceptionhandling;

import java.io.FileReader;
import java.io.IOException;
//FileNotFoundException
//Unhandled Exception type FileNotFoundException
//Scenario 1: When we create an object of FileReader
//Scenario 2: When the file is not available...!!
// java.io.FileNotFoundException: D:\CORJAVA\D1\newfile.txt 
//(The system cannot find the path specified)

public class TestChEx2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started");
		
		//Unhandled Exception type    IOException
		FileReader fr = new FileReader("D:\\COREJAVA\\D1\\newfile.txt");
		///If path is wrong or there is no file in the folder then it terminates abnormally
		/// To avoid abnormal termination we must use try-catch blocks
		int i=fr.read();
		while(i!=-1) {
			System.out.print((char)i);
			i=fr.read();	 //Unhandled Exception type IOException
			Thread.sleep(100);
		}
		System.out.println();
		System.out.println("main method ended");
	}

}
