package com.java.oops.polymorphism;
//compile time polymorphism
public class MethodOverLoading {
	
	// 1. Base method
    void show(String msg) {
        System.out.println("Message: " + msg);
    }

    // 2. Overloaded by changing the number of parameters
    void show(String msg, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(msg);
        }
    }

    // 3. Overloaded by changing the data type of parameters
    void show(int number) {
        System.out.println("Number: " + number);
    }

    // 4. Overloaded by changing the order of parameters
    void show(int id, String name) {
        System.out.println("ID: " + id + ", Name: " + name);
    }


	public static void m1()
	{
		System.out.println("M1");
	}
	
	public static void m1(int a)
	{
		System.out.println("int M1");
	}
	
	public static void m1(char a)
	{
		System.out.println("char M1");
	}
	
	public static void m1(float a)
	{
		System.out.println("float M1");
	}
	
	public static void m1(String a)
	{
		System.out.println("String M1");
	}
	
	public static void m1(boolean a)
	{
		System.out.println("boolean M1");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		m1(true);

	}

}
