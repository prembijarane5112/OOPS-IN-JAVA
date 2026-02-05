package com.Encapsulation;

public class instagram {

	//outside class direct accesss of variable is denied ;
	
	private String Username;
	private String Email;
	private  String Password;
	
	
	//setter
	public void setUsername(String username)
	{
		this.Username=username;
	}
	
	//getter 
	public String getUsername()
	{
		return this.Username;
	}
	
	//email--setter
	public void setEmail(String Email)
	{
		this.Email=Email;
	}
	//getter
	public String getEmail()
	{
	return Email;	
	}
	
	
	//password-- setter
	public void setPassword(String Password)
	{
		this.Password= Password;
	}
	
	//getter
	public String getPassword()
	{
		return Password;
	}
	}


