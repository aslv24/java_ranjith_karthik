package com.java.String;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="Java";
		
		String s2=new String("      Java    ");
		
		System.out.println(s1.hashCode());
		
		System.out.println(s2.hashCode());
		
		System.out.println(s1.toLowerCase());
		
		System.out.println(s1.toUpperCase());
		
		System.out.println(s1.equals("java"));
		
		System.out.println(s1.equalsIgnoreCase("java"));
		
		System.out.println(s1.startsWith("sel"));
		
		System.out.println(s1.endsWith("sel"));
		
		System.out.println(s1.contains("av"));
		
		System.out.println(s1.indexOf("a"));
		
		System.out.println(s1.lastIndexOf("a"));
		
		System.out.println(s1.charAt(0));
		
		System.out.println(s1.replace('a', '@'));
		
		System.out.println(s1.concat(" programming"));
		
		System.out.println(s2.trim());
		
		

	}

}
