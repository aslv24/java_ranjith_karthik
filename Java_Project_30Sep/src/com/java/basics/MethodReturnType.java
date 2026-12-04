package com.java.basics;

public class MethodReturnType {
	
	
	String a="";
	
	MethodReturnType m;
	
	public int add(int a,int b)
	{
		return a+b;
	}
	
	public int sub(int a,int b)
	{
		return a-b;
	}
	
	public static MethodReturnType getObject()
	{
		return new MethodReturnType();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int addValue=getObject().add(100, 200);
		
		int subValue=getObject().sub(500, 100);
		
		System.out.println(addValue);
		
		System.out.println(subValue);
		
		System.out.println(addValue+subValue);

	}

}
