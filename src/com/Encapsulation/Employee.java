package com.Encapsulation;

public class Employee {

	private int id;
	private String name;
	private int  salary;
	private String depart;
	private String gender;
	private String address;
	
	
	//setter 
	public void setid(int id)
	{
     this.id= id;	
	}
	//getter
	public int getid()
	{
		return 101;
	}
public void setname(String name) {
	this.name=name;

}
public String getname()
{
	return this.name;
}

public void setsalary(int salary)
{
	this.salary=salary;
}

public int getsalary()
{
	return this.salary;
}


public void setdepart(String depart)
{
	this.depart=depart;
}
  public String getdepart()
  {
	return this.depart;
}
  
   public  void setgender(String gender)
   {
	   this.gender=gender;
   }
   
   public String getgender()
   {
	  return this.gender;
   }
   
   public void setaddress(String address)
   {
	   this.address=address;
   }
   
  public String getaddress()
  {
	  return this.address;
  }
  
  
}

