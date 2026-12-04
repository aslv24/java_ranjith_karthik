package com.java.arraydemo;

public class OneDimArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=1000;
		
		int a[]= {1,2,3,4,4,4,4,4,4,4,5,6,7,8,9,10,11,12,13};  //literal
		
		int b[]=new int[1000];//using new keyword
		
		b[0]=1;
		b[1]=2;
		b[2]=3;
		b[3]=4;
		b[4]=5;
		b[5]=6;
		b[6]=7;
		b[7]=8;
		b[8]=9;
		b[9]=10;
		
		System.out.println(a.length);
		
		System.out.println(b.length);
		
		
		for(int i=0; i<b.length;i++)
		{
			System.out.println(b[i]);
		}

	}

}
