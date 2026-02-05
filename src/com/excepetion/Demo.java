package com.excepetion;

public class Demo {
	
	public static void main(String args[]) {
		
	
		try {
		int arr[] = {1,2,4,5};
		System.out.println(arr[10]);
		}
		catch (ArrayIndexOutOfBoundsException i)
		{
			System.out.println(i.getMessage());
		}
//	System.out.println("hi");
//	
//	System.out.println("hi");
//	
//	System.out.println("hi");
//	
//	System.out.println("hi");
//	
//	System.out.println("hi");
//	
//	System.out.println("hi");
//	
//	System.out.println("hi");
//	
//	System.out.println("hi");
//	
//	System.out.println("hi");
//	try {
//	System.out.println(20/0);
//	}
//	catch(ArithmeticException i)
//	{
//		System.out.println("cant divide by zero");
//	}
//	System.out.println("hi");
//	
//	System.out.println("hi");
//	
//	System.out.println("hi");
//
}
}