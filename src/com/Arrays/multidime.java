package com.Arrays;

public class multidime {
	public static void main(String args[])
	{
//		int[][] number= new int[3][4];
		
//		1 st dime
		
//		number[0][0] =100;
//		number[0][1]=200;
//		number[0][2]=322;
//		
//		//2nd dimme
//		number[1][0]=300;
//		number[1][1]=500;
//		number[1][2]=433;
//		for(int i=0;i<3;i++)
//		{
//			for(int j=0;j<4;j++) {
//				System.out.println(number[i][j]);
//			}
//		}
//	}
//}
		
		
		
		String str[][] = new String [2][3];
		
		str[0][0]="ram";
		str[0][1]="krishna";
		str[0][2]="hari";
		
		str[1][0]="aksash";
		str[1][1]="pankaj";
		str[1][2]="rrr";
		
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<3;j++) {
				System.out.println(str[i][j]);
			}
		}
	}
}