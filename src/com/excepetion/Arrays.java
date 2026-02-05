package com.excepetion;
import java.util.Scanner;
public class Arrays {

	public static void main(String args[])
	{
//		int marks=54;
//		int  marks2 = 32;
//		int marks4 = 22;
//		
//		int[] marks; //declaration
//		
//		marks= new int[4];  //intitializarion (size);
		
		int[] marks = new int[5];
//inititalixzation
//		marks[0]= 222;
//		marks[1] =111;
//		marks[2]=2222;
//		marks[3] =3333;
//		marks[4]=4444;
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter array element");
		
//		for(int i=0;i<=4;i++) {
//			
////			marks[i]= 100+i; //100 101 102 103
//			System.out.println("enter value of index" +i);
//			marks[i]=sc.nextInt();
//			
//
//		}
//
//		//0
////		declaration
//		System.out.println("array element are ...\n");
//		for(int i=0;i<=4;i++ )
//		{
//			System.out.println("value at index : " +i+ " is :" +marks[i]);
//		}
		
//		System.out.println(marks[0]);
// System.out.println(marks[1]);
// System.out.println(marks[2]);
// System.out.println(marks[3]);
// System.out.println(marks[4]);
// 
		
	String [] names = new String[3]; //declaration and initializationi in one line;
	
//	names[0]="ram";
//	names[1] ="krushna";
//	names[2]= "hari";
	
	for(int i=0;i<names.length;i++)
	{
		System.out.println("enter value of index:" +i);
		names[i]= sc.next();
	}
	System.out.println("Array element are: \n");
	
	for (int i = 0; i < names.length; i++) {
		
		System.out.println("value at index : " +i+ " : " +names[i]);
	}
	
//	System.out.println(names[0]);
//	System.out.println(names[1]);
//	System.out.println(names[2]);
	
//	System.out.println(names[3]); //invalid arrays size is 3 
	}
}
