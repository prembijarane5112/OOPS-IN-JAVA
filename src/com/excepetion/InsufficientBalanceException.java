package com.excepetion;

public class InsufficientBalanceException  extends RuntimeException{

	 public InsufficientBalanceException(String msg)
	{
		super(msg);
	}
}
