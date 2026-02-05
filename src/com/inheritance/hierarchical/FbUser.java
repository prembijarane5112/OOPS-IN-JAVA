package com.inheritance.hierarchical;

public class FbUser  extends User{

	String follower;
	int post;
	
	FbUser(String username,String password,String follower,int post)
	{
		super(username,password);
		this.follower=follower;
		this.post =post;
		
	}
	void showFbuser()
	{
		System.out.println("follower:"+follower);
		System.out.println("post:"+post);
	}
}
