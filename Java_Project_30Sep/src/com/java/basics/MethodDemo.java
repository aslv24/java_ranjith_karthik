package com.java.basics;

public class MethodDemo {
	
	public static void m1()
	{
		System.out.println("m1");
	}
	
	public static void m2()
	{
		m1();
		System.out.println("m2");
	}
	
	public void m3()
	{
		System.out.println("m3");
	}
	
	public void m4()
	{
		m3();
		System.out.println("m4");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		m2();
		
		
		new MethodDemo().m4();

	}

}
