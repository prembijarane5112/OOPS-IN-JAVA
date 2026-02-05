package com.Arrays;

//import java.util.Scanner;
////Create an array of 5 integers and print all elements using a loop
///
///
public class printarray {
//	public static void main(String args[])
//	{
//		int[] arr= {24,242,24,2,145,7};
//		for(int i=0;i<arr.length;i++)
//		{
//			System.out.println(arr[i]);
//		}
//	}
//}


//2==>Sum of Elements
//Find the sum of all elements in an integer array.

public static void main(String args[])
{
	int[] arr= {34,2,5,2,6};
	int sum=0;
	for(int i=0;i<arr.length;i++)
	{
		 sum=sum+arr[i];
}
	System.out.println("sum of given array is:"+sum);  
}
}