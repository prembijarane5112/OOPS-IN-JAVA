package oops.com.Methods;

public class user {
	//instance varibble
  String username;
  String password;
  
  static String address; //static varible
  
   user(String username,String password)
   {
	   this.username=username;
	   this.password=password;
   }
  void show()
  {
	  System.out.println("username:"+username);
	  System.out.println("password:"+password);
	  System.out.println("address:"+address);
	  
	  System.out.println("=========");
  }
  
  
  //static method;
  static void getcount()
  {
	  System.out.println("static method");
  }
  public static void main(String args[])
  {
	  
	  user.getcount();
	  
	  user.address="pune";	  
	  
	  user u =new user("prem","2123");
	  u.show();
	  user u2 =new user("aadi","232");
	  u2.show();
	  
	  

	
  }
}
