package oops.com.Methods;

public class fourTypeMEthod {
	//in this type with return type and with a parameter
	
//	1-->Write a method that accepts two integers and returns their sum.
//	 int sum(int a, int b)
//	 {
//		 return a+b;
//	 }
//	 
	
	
//	 2==>Write a method that accepts two numbers and returns maximum.
	 
	
//	int maxnumber(int a,int b) {
//		if(a>b) {
//			return a;
//		}
//		else 
//				return b;
//	
//	}
	
	
	
//	3==>Write a method that accepts a number and returns sum of digits.

//	int sumofdigit(int num) {
//		
//		int sum=0;
//		while(num > 0) {
//			int rem= num % 10;
//			sum+=rem;
//			num = num /10;
//			
//		
//	}
//		
//		return sum;
//		
//	}
	
	
	
//	4==>Write a method that accepts a number and returns square of number.
	
	 int squareofno(int num) {
		 
		return num*num;
	 }
	
	
	
	
public static void main(String args[])
{
	fourTypeMEthod s = new fourTypeMEthod();
//	   int a = s.sum(4, 4);
//	 int a =s.maxnumber(35, 60);
//	 int a =s.sumofdigit(3453);
	int a=s.squareofno(9);
	   System.out.println(a);
}

}
