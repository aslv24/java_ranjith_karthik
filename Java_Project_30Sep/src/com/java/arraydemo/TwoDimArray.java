package com.java.arraydemo;

public class TwoDimArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		int a[] = { 
				1,
				2, 
				3, 
				4,
				5, 
				6, 
				7, 
				8 
		};
		  
		int tt[][]= {
				{1,2,3,4,5,6,7,8},
				{1,2,3},
				{1,2,3,4,5,6,7},
				{1,2,3,4},
				{1,2,3,4,5},
				{1,2,3,4,5,6,7,8,9,10},
				{1,2},
				{1,2,3,4,5,6,7,8},
				{1}	
		}; 
		
		System.out.println("Total Row Count of Array: "+tt.length);
		
		System.out.println("====================================================");
		
		System.out.println("0th row Column Count: "+tt[0].length);
		System.out.println("1st row Column Count: "+tt[1].length);
		System.out.println("2nd row Column Count: "+tt[2].length);
		System.out.println("3rd row Column Count: "+tt[3].length);
		System.out.println("4th row Column Count: "+tt[4].length);
		System.out.println("5th row Column Count: "+tt[5].length);
		System.out.println("6th row Column Count: "+tt[6].length);
		System.out.println("7th row Column Count: "+tt[7].length);
		System.out.println("8th row Column Count: "+tt[8].length);
		
		for(int i=0; i<tt.length;i++)
		{
			for(int j=0; j<tt[i].length;j++)
			{
				System.out.print(tt[i][j]+","); //00 01 02
			}
			System.out.println();
		}
		
		System.out.println("=============================================");
		
		for(int m[]:tt)
		{
			for (int n : m)
			{
				System.out.print(n+",");
			}
			System.out.println();
		}
		
		
		
//		int ttt[][][]= {
//				{
//						{1,2,3,4,5,6,7,8},
//						{1,2,3},
//						{1,2,3,4,5,6,7},
//						{1,2,3,4},
//						{1,2,3,4,5},
//						{1,2,3,4,5,6,7,8,9,10},
//						{1,2},
//						{1,2,3,4,5,6,7,8},
//						{1}
//				},
//				{
//						{1,2,3,4,5,6,7,8},
//						{1,2,3},
//						{1,2,3,4,5,6,7},
//						{1,2,3,4},
//						{1,2,3,4,5},
//						{1,2,3,4,5,6,7,8,9,10},
//						{1,2},
//						{1,2,3,4,5,6,7,8},
//						{1}	
//				}
//		}; 

	}

}
