package oops.com.constructor;

public class Student {
int id;
String name;
double marks;

	//non parameterized constructor --> the constructor which dont have any parameter is called 
	
	Student(){
		System.out.println("non paramterized constructor");
	}
	
	//parameterized constructor --> the constructor which having parameters called parameterized constructor
	
	Student (int id,String name,double marks)
	{
		
		this.id=id;
		this.name=name;
		this.marks=marks;
		
		display();
	}
	
	void display(){
		System.out.println("id:"+id);
		System.out.println("name:"+name);
		System.out.println("marks:"+marks);
		
	}
	
	public static void main(String args[]) {
		//anonymous object-->the object dont have any name
	new Student(2,"ajay",34.43);
//	s1.display();
	 
	System.out.println("==========");
	//anonymous object:
	new Student(1,"prem",49);
//		s2.display();
	}
	
}
