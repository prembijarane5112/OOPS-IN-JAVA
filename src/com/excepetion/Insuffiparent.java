package com.excepetion;
import java.util.Scanner;
public class Insuffiparent {
	void showbalance()
	{
		double balance =10000;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter withdraw balance");
		double  wbalance=sc.nextDouble();
		
		if(wbalance < balance) {
			System.out.println("withdraw success");
		}
		else {
			
			throw new InsufficientBalanceException("withraw amount is big");
		}
		
	}
	
	public static void main(String args[])
	{
		Insuffiparent s = new Insuffiparent();
		try {
		s.showbalance();
		}
		catch(InsufficientBalanceException e )
		{
			System.out.println(e.getMessage());
		}
		}
		

}
