package com.excepetion;

public class Prem {
	static String name;
	public static void main(String args[])
	
	{
	try {	
		System.out.println(name.length());
	}
	catch(NullPointerException i) {
		System.out.println(i.getMessage());
	}
	
	System.out.println("hii prem");

	}
}
