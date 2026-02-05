package com.abstraction;

public class UPI extends Bank {

	void pay(double amount)
	{
		System.out.println("amount using upi ="+amount);
	}
	
	public static void main(String args[])
	{
//		UPI U = new UPI();
//		U.pay(50000);
		Bank sbi = new SBI(); //referance 
	sbi.pay(354000);
		
		Bank upi = new UPI();
		upi.pay(32222);
	}
}
