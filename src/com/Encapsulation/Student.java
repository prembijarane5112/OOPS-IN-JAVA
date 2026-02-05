package com.Encapsulation;

public class Student {
	private int id;
	private String name;
	private int marks;
	private int standard;
	private int mobileno;
	
	//setter
	public  void setid(int id)
	{
		this.id=id;
	}
	
	//getter
	public int getid()
	{
		return this.id;
	}
	
	public void setname(String name) {
		this.name=name;
	}
	
	public String getname()
	{
		return this.name;
	}
	
	public void setmarks(int marks)
	{
		this.marks=marks;
	}
	public int getmarks()
	{
		return this.marks;
	}
	
	public void setstandard(int standard)
	{
		this.standard=standard;
	}
	public int getstandard()
	{
		return this.standard;
	}
	
	public void setmobileno(int mobileno)
	{
		this.mobileno=mobileno;
	}
	
	public int getmobileno()
	{
		return this.mobileno;
	}
}
