package com.polymorhpism;

//complile time poly(static,method overloading,early binading)

//method overloading/compile time polymorphism --> if class having 2 or more same name methods but diffrent parameter list is called method overloading 
public class Student {

	
	void Study( int x)
	{
	System.out.println("lapotop for study");
	}
	
	void Study()
	{
		System.out.println("notebook for study");
	}
	
	void Study(String s)
	{
		System.out.println("Tab for Study");
	}
	
	public static void main(String args[])
	{
		Student s = new Student();
		s.Study();
		s.Study(12);
		s.Study("prem");
	}
}
