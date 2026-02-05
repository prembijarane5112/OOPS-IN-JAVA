package oops.com;

public class Employee {
	int id;
	String name;
	double salary;
	
	
	public static void main(String args[])
	{
		
		Employee e1 =new Employee();
		e1.id=101;
		e1.name="prem";
		e1.salary =340000;
		
		System.out.println(e1.id);
		System.out.println(e1.name);
		System.out.println(e1.salary);
		
		
		Employee e2 =new Employee();
		e2.id=102;
		e2.name="nagesh";
		e2.salary=38000;
		System.out.println(e2.id);
		System.out.println(e2.name);
		System.out.println(e2.salary);
		
	}

}
