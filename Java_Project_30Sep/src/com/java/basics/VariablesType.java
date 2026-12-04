package com.java.basics;

public class VariablesType {
	
	
	String trainerName="Logesh"; //global variable  static/instance
	
	public static void m1()
	{

		System.out.println(new VariablesType().trainerName);
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		m1();
		
		System.out.println(new VariablesType().trainerName);
		

	}

}
