package oops.com;

public class method {
	//instance variable
	
	String usernme;
	
	String password;
	
	String email;
	
	String addresss;
	
	void setuser(String username , String password ,String email,String address) //local variable
	{
	this.usernme=username;
	this.password=password;
	this.email=email;
	this.addresss=address;
	}
	void showuser()
	{
		System.out.println("username:"+usernme);
		System.out.println("password:"+password);
		System.out.println("emai:"  +email);
		System.out.println("address:" +addresss);
	}
	public static void main (String args[])
	{
		method m1 =new method();
		m1.setuser("prem", "124","prem@gmail.com", "pune");
		
	m1.showuser();
	}

}
