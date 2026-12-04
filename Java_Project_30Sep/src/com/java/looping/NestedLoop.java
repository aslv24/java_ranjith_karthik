package com.java.looping;

public class NestedLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int m=0;
		
		for(int i=1; i<=5; i++) //i= 1 2 3 4 5 //outter loop
		{
			for(int j=1; j<=5; j++) //j=1 2 3 4 5 //inner loop 21*7
			{
				System.out.println("Hi");
				m++;
			}	
		}
		
		
		System.out.println(m);

	}

}
