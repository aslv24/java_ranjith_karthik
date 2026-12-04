package com.java.exceptionDemo;

public class FinallyKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10;
		
		int b=10;
		try {
			System.out.println(a/b);
			}
			catch(ArithmeticException e)
			{
				System.err.println("Please enter non zero numbers");
			}
			finally {
				System.out.println("Always Executable");
			}

	}

}
