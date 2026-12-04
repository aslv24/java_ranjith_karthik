package com.java.basics;

public class Test1 {
	
	
	public static Test1 t1;
	
	public static String out;

	public void m1()
	{
		System.out.println("M1 method");
	}
	
	public void m2()
	{
		System.out.println("M2 method");
	}
	
	public static void m3()
	{
		Test1.t1 = new Test1();
		Test1.t1.m2();
		System.out.println("M3 method");
	}
	
	public Test1() {
		System.out.println("I am Constructor");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Test1.t1 = new Test1();
		Test1.t1.m1();
		m3();
	
		
		

	}

}
