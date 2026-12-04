package com.java.exceptionDemo;

public class RunTimeExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10;
		
		int b=0;
		try {
		System.out.println(a/b);
		}
		catch(ArithmeticException e)
		{
			System.err.println("Please enter non zero numbers");
		}

	}

}
