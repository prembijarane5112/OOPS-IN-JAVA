package oops.com;

public class user {
	String username;
	String password;
	String email;
	String mobile;
	
	
	void setprem() {
		username="prem";
		password="123";
		email="prem@343";
		mobile="24443433";
		
	}
	void setram() {
		username="ram";
		password="1243";
		email="ram@234";
		mobile="45054034";
		
	}
	public static void main(String args[])
	{
		user u1=new user(); //object 1
		u1.setprem();
//        username="prem";
//		u1.password="123";
//		u1.email="abc@gmail.com";
//		u1.mobile="943432443";
		
		System.out.println(u1.username);
		System.out.println(u1.password);
		System.out.println(u1.email);
		System.out.println(u1.mobile);
		
		System.out.println("===========");
		
		user u2=new user();//object 2
		
//		u2.username="ajay";
//		u2.password="111";
//		u2.email="xyz@gmail.com";
//		u2.mobile="2434655444";
		u2.setram();
		
		System.out.println(u2.username);
		System.out.println(u2.password);
		System.out.println(u2.email);
		System.out.println(u2.mobile);
		
		System.out.println("===========");
		
		user u3=new user();//create object 3
		
		u3.username="akshay";
		u3.password="511";
		u3.email="abcd@gmail.com";
		u3.mobile="123456778";
		
		System.out.println(u3.username);
		System.out.println(u3.password);
		System.out.println(u3.email);
		System.out.println(u3.mobile);
		
		System.out.println("===========");
		
		user u4=new user(); //object 4
		u4.username="vijay";
		u4.password="123";
		u4.email="vijay@gmail.com";
		u4.mobile="955959344";
		

		System.out.println(u4.username);
		System.out.println(u4.password);
		System.out.println(u4.email);
		System.out.println(u4.mobile);
		
		
		System.out.println("===========");
		
		
		user u5=new user(); //object 5
        u5.username="pravin";
        u5.password="359";
        u5.email="pravin2@gmail.com";
        u5.mobile="435345433";
        

		System.out.println(u5.username);
		System.out.println(u5.password);
		System.out.println(u5.email);
		System.out.println(u5.mobile);
		
		
		
	}

}
