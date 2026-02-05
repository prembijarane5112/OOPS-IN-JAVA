package com.excepetion;

import java.util.Scanner;

public class wrongageexp {
	
	void dispaly()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age");
		int age =sc.nextInt();
		
		if(age  > 18)
		{
			System.out.println("age is allow");
		}
		else 
		{
		 throw new WrongAgeException("this is wrong age:");
		
		}
	}
	
	public static void main(String args)
	{
		wrongageexp a = new wrongageexp();
		a.dispaly();
	}

}
