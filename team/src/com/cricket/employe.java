package com.cricket;

public class employe {
	int empid;
	String ename;
	int salary;
	String dept;
	static int countryid;
	static String countryname;

	public static void main(String[] args) {
		System.out.println("***************object-1***************");

		employe e = new employe();
		countryid = 53;
		countryname = "india";
		e.empid = 1;
		e.ename = "yash";
		e.salary = 25000;
		e.dept = "tester";
		System.out.println("country id:" + countryid);
		System.out.println("country name:" + countryname);
		System.out.println("employe id:" + e.empid);
		System.out.println("employe name:" + e.ename);
		System.out.println("employe salary:" + e.salary);
		System.out.println("employe dept:" + e.dept);

		System.out.println("***************object-2***************");
		countryid = 54;
		countryname = "barath";
		e.empid = 1;
		e.ename = "akash";
		e.salary = 25000;
		e.dept = "tester";
		System.out.println("country id:" + countryid);
		System.out.println("country name:" + countryname);
		System.out.println("employe id:" + e.empid);
		System.out.println("employe name:" + e.ename);
		System.out.println("employe salary:" + e.salary);
		System.out.println("employe dept:" + e.dept);
	}

}
