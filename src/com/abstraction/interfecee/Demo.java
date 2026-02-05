package com.abstraction.interfecee;

public class Demo implements Test,Test2 ,Test3{

@Override
public void login()
{
	System.out.println("login success");
}

//test interface
@Override
public void register()
{

	System.out.println("register");
}
@Override 
//test 2 interface
public void show()
{
	System.out.println("show method in test2 interferance");
}

//test 3 interface

 //test 2 method
public void add()
{
	System.out.println("add method");
}

//test 3 interface
public void fun()
{
	System.out.println("fun method");
}
public static void main(String args[])
{
	System.out.println(Test.name);
	System.out.println(Test.id);
	Test.m1(); // static keyword access class name
	Demo d = new Demo();
	d.login();
	d.m2();
}

	
}
