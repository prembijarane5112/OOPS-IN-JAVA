package oops.com;

public class Bank {

String bankname;
String ownername;
double bankbalance;

public static void main(String args[])
{
	Bank b1 =new Bank();
	b1.bankname="SBI";
	b1.ownername="aadi sir";
	b1.bankbalance=700000;
	
	System.out.println(b1.bankname);
	System.out.println(b1.ownername);
	System.out.println(b1.bankbalance);
	
	System.out.println("=============");

	Bank b2 =new Bank();
	b1.bankname="ICICI";
	b1.ownername="prem patil;";
	b1.bankbalance=800000;
	
	System.out.println(b1.bankname);
	System.out.println(b1.ownername);
	System.out.println(b1.bankbalance);
	
	System.out.println("=========");

	Bank b3 = new Bank();
	b3.bankname ="IPPB";
	b3.ownername ="aksahy rajput";
	b3.bankbalance=540000;
	
	System.out.println(b3.bankname);
	System.out.println(b3.ownername);
	System.out.println(b3.bankbalance);
	
	System.out.println("=============");
	
	Bank b4 =new Bank();
	b4.bankname ="HDFC";
	b4.ownername="nagesh halkambe";
	b4.bankbalance=54000;
	
	System.out.println(b4.bankname);
	System.out.println(b4.ownername);
	System.out.println(b4.bankbalance);
	
	System.out.println("==========");
	
	Bank b5 =new Bank();
	b5.bankname ="maharashtra bank";
	b5.ownername ="aditya kale";
	b5.bankbalance=300000;
	
	System.out.println(b5.bankname);
	System.out.println(b5.ownername);
	System.out.println(b5.bankbalance);
	
	
	
	
}
}
