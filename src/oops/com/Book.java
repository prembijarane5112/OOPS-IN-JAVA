package oops.com;

public class Book {
	//variable
	int bookid;
	String name;
	double price;
	String author;
	
	
	public static void main(String args[])
	{
		Book b1=new Book(); //object 1
		 
		b1.bookid=1;
		b1.name="rich dad poor dad";
		b1.price=250;
		b1.author="Robert T. Kiyosaki";
		
		System.out.println(b1.bookid);
		System.out.println(b1.name);
		System.out.println(b1.price);
		System.out.println(b1.author);
		
		System.out.println("===========");
		
		
		Book b2= new Book(); //object 2
		
		b2.bookid =2;
		b2.name="atomic habit";
		b2.price=300;
		b2.author="james clear";
		
		System.out.println(b2.bookid);
		System.out.println(b2.name);
		System.out.println(b2.price);
		System.out.println(b2.author);
		
		
		System.out.println("=============");
		
		
		Book b3=new Book();
		b3.bookid=3;
		b3.name="chemistry";
		b3.price=400;
		b3.author="prem";
		
	System.out.println(b3.bookid);
	System.out.println(b3.name);
	System.out.println(b3.price);
	System.out.println(b3.author);
	
	
	System.out.println("=========");
	
	Book b4=new Book(); //object 4
	b4.bookid=4;
	b4.name="mathematics";
	b4.price=600;
	b4.author="ajay";
	
	System.out.println(b4.bookid);
	System.out.println(b4.name);
	System.out.println(b4.price);
	System.out.println(b4.author);
	
	
	System.out.println("===========");
	
	Book b5=new Book();
	b5.bookid=5;
	b5.name="biology";
	b5.price=350;
	b5.author="ram";
	
	System.out.println(b5.bookid);
	System.out.println(b5.name);
	System.out.println(b5.price);
	System.out.println(b5.author);
	

	}

}
