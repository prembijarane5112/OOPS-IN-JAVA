package com.Encapsulation;

public class Emploaccess {
	
	public static void main(String args[])
	{
		Employee  e = new Employee();
	e.setid(101);
	e.setname("prem");
	e.setsalary(45000);
	e.setdepart("entc");
	e.setgender("male");
	e.setaddress("pune");
			
	
	
	
	
	System.out.println(e.getid());
	System.out.println(e.getname());
	System.out.println(e.getsalary());
	System.out.println(e.getdepart());
	System.out.println(e.getgender());
	System.out.println(e.getaddress());
	}
	

}
