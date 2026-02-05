package com.inheritance.multileval;

public class CollegeStudent  extends Student{
	String CollegeName;

	 CollegeStudent(int age,String name,String address,int StudentId,String CollegeName){
			super(age,name,address,StudentId);//student access 
			this.CollegeName=CollegeName;
			
			
		}
	 void showCollegeName() {
		 System.out.println("collegename:"+CollegeName);
	 }
}
