package com.cricket;

public class student1 {
	int rollno=53;
	String stname="surya";
	int age=22;
	char gender='M';
	char sec='A';
	int subj1=97;
	int subj2=97;
	int subj3=98;
	int subj4=100;
	int subj5=96;
	float perc=97.5F;
	String status="pass";
	char grade='A';
	

	public static void main(String[] args) {
		
		 student1 t1=new  student1();
		
		System.out.println("Roll number:"+ t1.rollno);
		System.out.println("name:"+ t1.stname);
		System.out.println("AGE:"+ t1.age);
		System.out.println("GENDER:"+ t1.gender);
		System.out.println("SEC:"+ t1.sec);
		System.out.println("******************MARKS*****************");
		System.out.println("SUBJECT-1:"+ t1.subj1);
		System.out.println("SUBJECT-2:"+ t1.subj2);
		System.out.println("SUBJECT-3:"+ t1.subj3);
		System.out.println("SUBJECT-4:"+ t1.subj4);
		System.out.println("SUBJECT-5:"+ t1.subj5);
		System.out.println("PERCENTAGE:"+ t1.perc);
		System.out.println("STATUS:"+ t1.status);
		System.out.println("GRADE:"+ t1.grade);
	}

}
