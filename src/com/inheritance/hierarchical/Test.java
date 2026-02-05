package com.inheritance.hierarchical;

public class Test {
	public static void main(String args[])
	{
		FbUser  f =new FbUser("prem","123","150k",2);
		f.showUser();
		f.showFbuser();
		
		System.out.println("=============");
		Wpuser w =new Wpuser("prem","123","534334334");
		w.showUser();
		w.showWhUser();
		
		System.out.println("============");
		
		InUser  i = new InUser("prem","232",323,544);
		i.showUser();
		i.showInUser();
		
		
		
	}

}
