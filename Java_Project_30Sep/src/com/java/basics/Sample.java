package com.java.basics;

public class Sample {
	
	public void m1()
	{
		System.out.println(11);
	}
	
	public void m2()
	{
		System.out.println(11.7566f);
	}
	
	public void m3()
	{
		System.out.println(156756754654541l);
	}
	
	public void m4()
	{
		System.out.println('s');
	}
	
	public static void m5()
	{
		System.out.println("Java");
	}
	
	public static void m6()
	{
		System.out.println("s");
	}
	
	public static void m7()
	{
		System.out.println("82727");
	}
	
	public static void m8()
	{
		System.out.println(true);
	}
	
	public static void main(String[] args) 
	{
		Sample obj=new Sample();//named
		obj.m1();
		obj.m2();
		obj.m3();
		new Sample().m4();//nameless
		Sample.m5();
		Sample.m6();
		Sample.m7();
		Sample.m8();
	}
	
	
}


	



