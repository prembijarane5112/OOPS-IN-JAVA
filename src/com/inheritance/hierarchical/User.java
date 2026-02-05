package com.inheritance.hierarchical;

public class User {
	String username;
	
	String password;
	
	User(String username,String password)
	{
		this.username=username;
		this.password=password;
	}

	void showUser()
{
		System.out.println("username:"+username);
		System.out.println("password:"+password);
		
}
}
