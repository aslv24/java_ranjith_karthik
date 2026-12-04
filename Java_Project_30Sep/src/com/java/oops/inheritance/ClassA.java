package com.java.oops.inheritance;

public class ClassA {

	public void m1()
	{
		System.out.println("I am M1");
	}
	
	public ClassA() {
		System.out.println("Parent Contructor");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		new ClassA().m1();

	}

}
