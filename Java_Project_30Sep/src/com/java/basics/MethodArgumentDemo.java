package com.java.basics;

public class MethodArgumentDemo {

	
	public static void add()
	{
		System.out.println("This is Addition Function");
	}
	
	public static void add(int a,int b)
	{
		add();
		System.out.println(a+b);
	}

	
	public static void add(int a,int b,int c)
	{
		add();
		System.out.println(a+b+c);
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		add(10,30);
		
		add(12340,32340);
		
		add(12340,324230);
		
		add(12340,304566);
		
		add(10234,36780);
		
		add(10567456,3354340);
		
		add(13450,30456);
		
		
		add(234, 2340, 3450);
		
		
		

	}

}
