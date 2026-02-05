package com.inheritance.hierarchical;

public class Wpuser extends User {
	
	String whatsapNumber;

	Wpuser(String username,String password,String whatsapNumber)
	{
		super(username,password);
		this.whatsapNumber=whatsapNumber;
	}
	
	void  showWhUser()
	{
		System.out.println("Whatsapnumber:"+whatsapNumber);
	}
}