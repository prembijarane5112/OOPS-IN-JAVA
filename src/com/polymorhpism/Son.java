package com.polymorhpism;

public class Son  extends Father{

//	@ override
	void bankBalance()
	{
		bankBalance ="1crore";
		System.out.println(bankBalance);
		
	}
	
	
	void login()
	{
		//update the login
int otp =121;

   if(otp == 121) {
	System.out.println("login success");
}
   else {
	System.out.println("loign failed");
}
   
	}
	public static void main(String args[])
	{
		
		Father father = new Father();
		father.bankBalance();
	
	Son son = new Son();
	son.bankBalance();
	son.login();
}
}
