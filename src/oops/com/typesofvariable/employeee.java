package oops.com.typesofvariable;

public class employeee {
	

	int id; // instance variable
	String name;
	double salary;
	int age;
	
	static String componyname; //static variable;
	
employeee(int id,String name,double salary,int age) //local
{
	this.id=id;
	this.name=name;
	this.salary=salary;
this.age=age;
}

void disaply() {
	System.out.println("compony name:"+componyname);
	System.out.println("id:"+id);
	System.out.println("name:"+name);
	System.out.println("salary:"+salary);
	System.out.println("age:"+age);
	
	System.out.println("============");
	
}
void calculatesalary() {
	int workingday=22;
	int dailysalary=1100;
	
	 salary= workingday * dailysalary;
	
}
public static void main(String args[])
{
	
	employeee.componyname="tcs";
employeee e1= new employeee(1,"prem",32333,32);
e1.disaply();


employeee e2 = new employeee(2,"ram",43333,22);
e2.disaply();


employeee e3  = new employeee(3,"hari",40000,44);
e3.disaply();

}
}
