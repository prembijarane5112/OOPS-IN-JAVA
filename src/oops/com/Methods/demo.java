package oops.com.Methods;
import java.util.Scanner;
public class demo {
//method without return type without parameter
	
	void add()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter first number");
		int a=sc.nextInt();
		
		System.out.println("enter second number:");
		int b=sc.nextInt();
		
//		 int sum = a+b;
		 
		System.out.println("sum of given is:"+(a+b));
	
	}
	
	void show()
	{
		for(int i=1;i<=10;i++) {
			System.out.println("hii prem");
		}
	}


	
	
//	2--> method without return type with parameter'
	
	 void doAddition(int x, int y) //parameter
	 {
		 System.out.println("sum:" +(x+y));
	 }
	
	 
	 
	 
	  void setname( String name)
	  {
		  System.out.println("name is:"+name);
	  }
	  
	  
	  
//3-->with return type and without parameter 
	
	String getNumber()
	{
		String s="prem";
		int a=100;
//		return a;
		return s;
	} 
	
	String  getName()
	{
		String a="prem";
		
		String b="jat";
		
		int i=100;
		int j=100;
		return a+b+(i+j);
		
		//bracket willl get priority
		//concate a string = premjat
//		/check your return value and decides the return type
//		you can return only one value at a time
	}
	

	
//	44->method with return type and with parameter
	 int display(int x,int y)
	 {
		 return x+y;
		 
	 }
	 
	 boolean ismarried(boolean b,int x)
	 { 
		return x % 2 == 0; //result =>boolean 
	 }

	

//		d1.doadd(43,24); //argument
//		d1.setname("prem");
//		d1.add();
//		d1.mix();
//		 float p=d1.getnumber();
//		String p=d1.getname();
		
////		
public static void main(String args[])
{
	 demo d= new demo();
//	 d.add();
//	 d.doAddition(24, 40);//argument
//	 String x= d.getNumber();
//	  String  x=d.getName();
//	  int x=d.display(100,32);
	 boolean x=d.ismarried(false,10);
	 System.out.println(x);
	 
	 
	 demo d2 = new demo();
//	 d2.show();
//	 d2.setname("prem");
}
}