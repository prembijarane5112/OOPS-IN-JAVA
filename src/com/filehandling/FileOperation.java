package com.filehandling;
import java.io.File;
import  java.io.FileReader;
 public class FileOperation {
	
//	 static void readFileDate()
//	 {
		
		 
		 //	try {
	 
//		
//	
//		FileReader fr= new FileReader("C:\\Users\\prem Bijarane\\OneDrive\\Documents\\Desktop\\new file\\file.txt");
//	
////	fr.read(); // read int data only
//		int data;
//		while((data= fr.read()) != -1)
//		{
//			System.out.print((char)data);
//		}
//		
//	}
//	
//	catch(Exception e)
//	{
//	System.out.println(e.getMessage());
//	}
//	}
//	
	 
	 
	 
	public static void main(String[] args)
	{
		
		
		//deleting a files 
		File file = new File("C:\\Users\\prem Bijarane\\OneDrive\\Documents\\Desktop\\new file\\hi.cpp");
     
		file.delete();
		
     
		//		readFileDate();
	}
}

 