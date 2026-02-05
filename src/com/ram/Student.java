package com.ram;

public  class Student {
	final int id=122;
	
	   static String collegeName="DPCOE";
	public  Student()
	 {
		 System.out.println("student protected");
	 }
	 
	static void study()
	{
		System.out.println("student are doing study using laptop");
	}
	
	 final void login()
	{
		
	}
	
	
	void display()
	{
Student.study();
System.out.println("collegename:"+collegeName);	
System.out.println("===========");
	}
	
	protected void show()
	 {
		 System.out.println("show method");
	 }
	
	public static void main(String args[])
	{
		Student s = new Student();
		s.display();
		
		Student s2 = new Student();
		s2.display();
		
		Student s3 = new Student();
		s3.display();
//		
//		System.out.println(s.id);
//	s.show();
	}

}
