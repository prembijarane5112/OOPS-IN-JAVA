package com.excepetion;
import java.util.Scanner;
public class A {
	
	 void checkAge()
	 {
		 Scanner sc =new Scanner(System.in);
		 System.out.println("enter age:");
		 int age= sc.nextInt();
		 
		 if(age >=18)
		 {
			System.out.println("eligible for driving");
		 }
		 else {
			
			 throw new AgeNotValidException("age not valid for driving");
		 }
			 
	 }

	 public static void main(String args[])
	 {
		 A  a= new A();
		 try {
		 a.checkAge();
		 }
		 catch(AgeNotValidException i) {
			 System.out.println(i.getLocalizedMessage());
		 }
		 }
	 
}
