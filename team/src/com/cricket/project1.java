package com.cricket;

public class project1 {
	public static void method1()
	{
		System.out.println("method..1");
		method2();
		
	}
	
	public static void method2()
	{
		System.out.println("method..2");
		project1 p = new project1();
		p.method3();
	}
	
	void method3()
	{
		System.out.println("method..3");
		method4();
	}
	void method4()
	{
		System.out.println("method..4");
	}
	

	public static void main(String[] args) {
	System.out.println("main method..");
	method1();
	
	
	}
}


