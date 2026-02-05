package com.abstraction;

public class SBI  extends Bank{

	void pay(double amount)
	{
		System.out.println("paymnt using sbi  rs =:"+amount);
	}
	
	public static void main(String args[])
	{
		SBI s = new SBI();
		s.pay(30000);
	}
}
