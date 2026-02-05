package oops.com;

public class Student {
	String name;
	int age;
	String address;
	public static void main(String args[])
	{
		Student s1=new Student();
		s1.name="prem";
		s1.age =2;
		s1.address="pune";
		System.out.println(s1.name);
		System.out.println(s1.age);
		System.out.println(s1.address);
		
		System.out.println("========");
		
		Student s2 =new Student();
		s2.name="ajay";
		s2.age=23;
		s2.address="mumbai";
		System.out.println(s2.name);
		System.out.println(s2.age);
		System.out.println(s2.address);
		
		
		System.out.println("========");
		
		Student s3 =new Student();
		s3.name="ram";
		s3.age=32;
		System.out.println(s3.name);
		System.out.println(s3.age);
	}

}
