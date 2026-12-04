package com.java.oops.inheritance;

public class ClassB extends ClassA{

	public void m2()
	{
		System.out.println("I am M2");
	}
	
	public ClassB() {
		System.out.println("Child Contructor");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ClassB b=new ClassB();
		b.m2();
		b.m1();

	}

}
