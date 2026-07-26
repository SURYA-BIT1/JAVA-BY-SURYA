package com.cricket;

public class peram {
	void peram1() {
		System.out.println("peram1");
		peram2();
	}
void peram2() {
	System.out.println("peram2");
	peram3();
}
void peram3() {
	System.out.println("peram3");
	peram4();
}
public static void peram4() {
	System.out.println("peram4");
	peram5();
}
public static void peram5() {
	System.out.println("peram5");
}
static void display(String name, int age) {
    System.out.println(name + " " + age );
}
static void display(String name, int age, double salary) {
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Salary: " + salary);
}

	public static void main(String[] args) {
		System.out.println("hello peram");
	peram p=new peram();
	p.peram1();
	display("John", 20);
	display("peram",23);
	display("surya", 23 ,35000);
	}
 }

	


