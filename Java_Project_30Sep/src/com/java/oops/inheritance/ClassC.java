package com.java.oops.inheritance;

public class ClassC extends ClassB{

	public void m3()
	{
		System.out.println("I am M3");
	}
	
	public ClassC() {
		System.out.println("Child Contructor");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ClassC b=new ClassC();
		b.m3();
		b.m2();
		b.m1();

	}

}
