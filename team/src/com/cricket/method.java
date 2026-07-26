package com.cricket;

public class method {
	public static void method1(){
		System.out.println("method1..");
		method w= new method();
		w.method2();	
	}
  void method2() {
	System.out.println("method2..");
	method3();
}
public static void method3() {
	System.out.println("method3..");
	method m=new method();
	m.method4();
}
void method4() {
	System.out.println("method4..");
	method5();
}
	public static void main(String[] args) {
		
System.out.println("main method started");
method1();

}
	void method5(){
		System.out.println("method5..");
		
	}
	
	}



