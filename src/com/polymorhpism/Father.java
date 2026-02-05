package com.polymorhpism;

public class Father {
	
	String bankBalance="1lakh";
	void bankBalance()
	{
		
		System.out.println(bankBalance);
	}
	
	void login()
	{
		String username="prem";
		String password="123";
		
		if ( username.equals("prem") && password.equals("123") )
		{
			System.out.println("login success");
		}
		else {
			System.out.println("login failed");
		}
	}
}
