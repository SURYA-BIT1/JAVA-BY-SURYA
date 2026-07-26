package com.cricket;

public class identifiers {
	String st_name = "surya";
	int st_age = 22;
	long salary = 35000;
	int rollno = 124;

	public static void main(String[] args) {
		identifiers i = new identifiers();
		System.out.println("student name:" + i.st_name);
		System.out.println("student age:" + i.st_age);
		System.out.println("salary:"+ i.salary);
		System.out.println("rollno:"+i.rollno);
	}
}
