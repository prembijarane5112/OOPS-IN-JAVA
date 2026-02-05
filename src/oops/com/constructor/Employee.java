package oops.com.constructor;

public class Employee {

	Employee(){
		System.out.println("non paramterized:");
	}
	
	Employee(int x){
		System.out.println("1 parameterized");
	}
	Employee(int x,int y)
	{
		System.out.println("2 paramteried");
	}
	
	
	public static void main(String args[])
	{
		Employee e= new Employee();
		
		
//		Employee e1 =new Employee(30);
//		Employee e2 =new Employee(20,23);
	}
}
