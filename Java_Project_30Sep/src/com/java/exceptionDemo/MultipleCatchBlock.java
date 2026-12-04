package com.java.exceptionDemo;

public class MultipleCatchBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,2,3,4,5};
		
		int b=0;
		
		try {
		System.out.println(a[10]/b);
		}
		
		
		catch(ArithmeticException e)
		{
			System.err.println("Please enter non zero numbers");
		}
		
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.err.println("Please check the array size");
			System.err.println("This is the max size of array -"+(a.length-1));
		}

	}

}
