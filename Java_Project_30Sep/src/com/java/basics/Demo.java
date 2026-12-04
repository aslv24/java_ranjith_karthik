package com.java.basics;

public class Demo {

	
	static
	{
		System.out.println("I am Static Block");
	}
	

	{
		System.out.println("I am Instance Block");
	}
	
	
	public static void m1()
	{
		System.out.println("I am M1 Method");
	}
	
	public Demo()
	{
		System.out.println("I am No arg Constructor");
	}
	
	public Demo(int a)
	{
		System.out.println("I am int arg Constructor");
	}
	
	public Demo(float a)
	{
		System.out.println("I am float arg Constructor");
	}
	
	public Demo(String a)
	{
		System.out.println("I am String arg Constructor");
	}
	
	public static Demo getObject()
	{
		return new Demo();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		new Demo(234);
		
		new Demo("");
		
		new Demo(213);
		
		new Demo(213.4f);
		
		new Demo(213);
		
		
		getObject();
		
		getObject();
		
		
		getObject();
		
		getObject();
		getObject();
		
//		m1();
//		
//		Candidate c=new Candidate();
//		c.candidateDegree();

	}

}
