package com.inheritance.multileval;

public class Human {
	int age;
	
	String name;
	
	String address;
	
	
	Human(int age,String name,String address){
		this.age=age;
		this.name=name;
		this.address=address;
	}

	
	void showHuman()
	{
		System.out.println("age:"+age);
		System.out.println("name:"+name);
		System.out.println("address:"+address);
	}
}
