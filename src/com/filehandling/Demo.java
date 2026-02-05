package com.filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
public class Demo {

	public static void main(String args[] ) throws  IOException  
	{
		//emp1.txt
		//emp2.txt
		
		FileWriter fw= new FileWriter("C:\\Users\\prem Bijarane\\OneDrive\\Documents\\Desktop\\new file\\prem.txt");
		
		int number[] = {23,53,25,55,77,32};
		String names[] = {"prem" ,"raj","samir"};
		
		 String nums=Arrays.toString(number);
		 String name=Arrays.toString(names);
  		
		 fw.write("number:"+nums);
		 
		 fw.write("\nname"+name);
		
		
		
		
//		int id=3;
//		String name="hari";
//		String address="jalgaon";
//		
//		fw.write("\n *********************");
//		fw.write("\n id:"+id);
//		fw.write("\n name:" +name);
//		fw.write("\n address:" +address);
		
	
//		for(int i=1;i<=10;i++)
//		{
////			fw.write("\n i am a son");
//			
////			 int number= (int) (Math.random()*1000);		
////		fw.write("\n random  number: " +number);
//		
//		}
		
		fw.flush(); //used to save date in file;
		System.out.println("date write");
		
//		for(int i=1;i<10;i++) {
//		File file = new File("C:\\Users\\prem Bijarane\\OneDrive\\Documents\\Desktop\\new file\\new\\emp '"+i+"'.txt.");
//		file.createNewFile();
//		
//		System.out.println("file created");
//
//		}
		}
} 