package com.inheritance.hierarchical;

public class InUser  extends User

{
	int following;
	int post;
	InUser(String username,String password,int follwing,int post)
	{
	super(username,password);
	this.following=following;
	this.post=post;
	}
	
	void showInUser()
	{
		System.out.println("following:"+following);
		System.out.println("post:"+post);
	}
}
