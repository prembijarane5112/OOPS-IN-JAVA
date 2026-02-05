package oops.com;

public class Product {
	int pid;
	String name;
	double price;
	int qty;
	
	public static void main(String args[])
	{
     Product p1=new Product();
	p1.pid=1;
	p1.name="sunscreen";
	p1.price=350;
	p1.qty=30;
	
	System.out.println(p1.pid);
	System.out.println(p1.name);
	System.out.println(p1.price);
	System.out.println(p1.qty);
	
	System.out.println("=============");
	
	Product p2 =new Product();
	p2.pid=2;
	p2.name="moisturizer";
	p2.price=500;
	p2.qty=10;
	
	System.out.println(p2.pid);
	System.out.println(p2.name);
	System.out.println(p2.price);
	System.out.println(p2.qty);
	
	System.out.println("============");
	
	Product p3 =new Product();
     p3.pid=3;
     p3.name="vaseline";
     p3.price=50;
     p3.qty=25;
     
     System.out.println(p3.pid);
     System.out.println(p3.name);
     System.out.println(p3.price);
     System.out.println(p3.qty);
     
     System.out.println("=============");
     
     
   Product p4 =new Product();
   p4.pid=4;
   p4.name="facewash";
   p4.price=230;
   p4.qty=14;
   
   System.out.println(p4.pid);
   System.out.println(p4.name);
   System.out.println(p4.price);
   System.out.println(p4.qty);
   
   System.out.println("============");
   
   Product p5 =new Product();
   p5.pid=5;
   p5.name="facemask";
   p5.price=300;
   p5.qty=5;
   
   System.out.println(p5.pid);
   System.out.println(p5.name);
   System.out.println(p5.price);
   System.out.println(p5.qty);
   
   System.out.println("===========");
		
		
	}

}
