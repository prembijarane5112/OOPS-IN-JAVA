package com.inheritance.multileval;

public class Test {
	public static void main(String args[])
	{
		CollegeStudent C= new CollegeStudent(21,"prem","pune",1,"DPCOE");
		C.showHuman();
		C.showStudent();
		C.showCollegeName();
		
		System.out.println("============");
		
		CollegeStudent C2= new CollegeStudent(27,"Ram","pune",1,"DPCOE");
		C2.showHuman();
		C.showStudent();
		C.showCollegeName();
		
		System.out.println("=========");
		Student s= new Student(21,"raj","mumbai",2);
		s.showHuman();
		s.showStudent();
		
		System.out.println("===========");
		
		Human h =new Human(21,"amol","jalgaon");
		h.showHuman();
	
	}

}
