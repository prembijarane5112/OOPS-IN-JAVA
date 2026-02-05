package com.Encapsulation;

public class studeaccess {
	public static void main(String args[])
	{
		Student s= new Student();
		s.setid(101);
		s.setname("prem");
		s.setmarks(545);
		s.setstandard(5);
		s.setmobileno(504030430);
		
		
		System.out.println(s.getid());
		System.out.println(s.getname());
		System.out.println(s.getmarks());
		System.out.println(s.getstandard());
		System.out.println(s.getmobileno());
	}

}
