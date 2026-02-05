package oops.com.Methods;

public class practisemethod {
	
//	1--> no return type and no paramter
//	Write a Java program to create a method that prints “Welcome to Java” (no argument, no return).

//	void print()
//	{
//		System.out.println("welcome to java");
//	}
	
	
//	3--> Write a method to print your name, branch, and college.
	
//	void studentinfo()
//	{
//		System.out.println("name: prem");
//		System.out.println("branch: entc");
//		System.out.println("college: dpcoe");
//	}
//	
//	
	
//	2->Create a method that prints all even numbers from 1 to 20.
	
//	void prints()
//	{
//		for(int i=0;i<=20;i++){
//			if(i % 2 == 0)
//			{
//				System.out.print(i);
//			}
//			System.out.println();
//		}
//	}
//	
	
// 4-->	Write a method that prints table of 5.
	
//
//	 void table(
//			 )
//	 {
//		 int num=5;
//		 for(int i=1;i<=10;i++ ) {
//			 System.out.println("table is:"+(num*i));
//		 }
//	 }
//	
//	
	
	
//	5->Write a method that prints sum of first 10 natural numbers.
	
//	void sumofnaturalno()
//	{
//	int sum=0;
//	for(int i=1;i<=10;i++) {
//		 
//	    sum+=i;
//		sum++;
//		
//	}
//	System.out.println(sum);
//	}
	
	
	
//	6 -- >Write a method that prints factorial of 5.
	
//	 void fact()
//	 {
//		 int fact=1;
//		 
//		 for(int i=1;i<=5;i++)
//		 {
//			 fact*=i;
//		 }
//		 System.out.println(fact);
//	 }
	
	
	
//	7-->Write a method to print:
////
//	*
//	**
//	***
//	****
	
//	void pater()
//	{
//	 for(int i=1;i<=4;i++) {
//		 
//	 
//		 for(int j=1;j<=i;j++) {
//	 
//		System.out.print("*");
//	}
//		 System.out.println();
//	 }
//	}
	
	
	
//	8--> weite method  to print
//	1
//	12
//	123
//	1234
	
	void numberpat()
	{
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(j);
			}
			System.out.println();	
			}
	}
 
	public static void main(String args[])
	{
		practisemethod p = new  practisemethod();
//		p.prints();
//		p.studentinfo();
//		p.table();
//		p.sumofnaturalno();
//       p.fact();
//		p.pater();
		p.numberpat();
	}
}
