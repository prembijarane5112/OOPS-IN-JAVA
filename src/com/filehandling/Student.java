package com.filehandling;
import java.io.FileWriter;
import java.io.IOException;
public class Student {

	public static void main(String [] args) throws IOException
	{
		
	
		//creating 5 object student
		Student s1 =new Student(1,"prem",20);
		Student s2 = new Student(2,"ram",22);
		Student s3 = new Student(3,"krishna",32);
		Student s4 = new Student(4,"hari",55);
		Student s5= new Student(5,"nag",75);
		
		
		FileWriter fr =new FileWriter("C:\\Users\\prem Bijarane\\OneDrive\\Documents\\Desktop\\new file\\Student.txt");
		fr.write(s1.toString());
		fr.write(s2.toString());
		fr.write(s3.toString());
		fr.write(s4.toString());
		fr.write(s5.toString());
	 	fr.flush();
	}
}
