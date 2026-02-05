package com.abstraction.interfecee;

public interface Test{
	 public static final  int id=11; //public static final int id;
	
	String name="prem"; //public static final
	
	public  abstract void login();  // nahitar void login() lihle tri chalel
	void register();//already assign compiler public abstract  nhi lihle tri chalel
	
	static void m1() {
		System.out.println("static m1");
		
	}
	
	default void m2() {
		System.out.println("default m2");
		m3();
		
	}
	private void m3()
	{
		
		System.out.println("private m3");
	}
	

}
