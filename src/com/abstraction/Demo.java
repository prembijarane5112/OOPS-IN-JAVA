package com.abstraction;

public class Demo extends Student {

	
	void login()
	{
		System.out.println("login method");
	}
	void register()
	{
		System.out.println("register");
	}
	
	void calculateMarks()
	{
		System.out.println("calculate marks");
	}
	
	public static void main(String args[])
	{
		Demo d = new Demo();
		d.login();
		d.register();
		d.calculateMarks();
		
	} 
}
