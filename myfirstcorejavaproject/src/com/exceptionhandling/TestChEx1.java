package com.exceptionhandling;

import java.io.File;
import java.io.IOException;
//For every checked exceptions there are 2 scenarios 
//Ex: IOException
//scenario 1:when compiler checks  -> createNewFile
//scenario 2:when you will get runtime Exception ->
//java.io.IOException: The system cannot find path specified at java
public class TestChEx1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f = new File("D:\\COREJAVA\\D1\\newfile.txt");
//		try{
//			f.createNewFile();//Unhandled exception type IOException
//		}catch(IOException e) {
//			System.out.println(e.getMessage());
//		}
		f.createNewFile();
		//throws is the keyword to satisfy the compiler when we have Checked Exception 
		///Difference between try catch vs throws ...?
		/// whenever you are looking for graceful termination then go for try catch blocks
		/// If you are looking for just to satify the compiler then go for throws...
		
		///Note:
		/// If any method throws an Exception ,the called method must throw the same Exception
		///  is the concept called Exception Propagation...
		
		 
	 
		///Can we use throws for Unchecked Exceptions?
		/// Yes But there is no impact...  
		System.out.println("main method ended");

	}

}
