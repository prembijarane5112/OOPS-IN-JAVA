package com.string;

public class Demo {

	public static void main(String args[])
	{
		//String class 
		//string is a final class and non-primitive datatype in java
		
		//string is sequence of character which are enclosed in double quotes
		
		
//		String name="prenm"; //string literal
//		
//		//String is array of charater;
//		
//		char c[] = {'a','b','c'};
//		//we can create string by using object
//		String s3 = new String (new char[] {'a','b','c'});//same as below
//		String s1 = new String(c); //string using character array
//		
//		String s2 =new String("ram"); //string using new keyword
//		System.out.println(s2);
//		
//		System.out.println(s1);
//		
//		
//		//we can create string by using stringbuffer and stringbuilder class
//		
		StringBuffer sb =new StringBuffer("prem"); //using stringbuilder class
		//sb.append("pratik");
		System.out.println(sb);
				
		
//		System.out.println(sb);
//		StringBuilder sf =new StringBuilder("ram"); //using stringbuffer class
//		System.out.println(sf);
//		
//		//String class is immutable(non-changing_) class in java...
		
		String str="pune";
		
		String p =str+"aadi";
	String x =str.concat("jalgaon");
//		System.out.println(x);
	System.out.println(p);	}
}
