package com.inheritance.multileval;

public class Student extends Human {
	int StudentId;
	
	Student (int age,String name,String address,int StudentId){
		super(age,name,address);
			this.StudentId=StudentId;
		
	}
	void showStudent()
	{
		System.out.println("studentId:"+StudentId);
	}
	

}
