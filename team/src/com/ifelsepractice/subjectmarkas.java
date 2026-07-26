package com.ifelsepractice;
import java.util.Scanner;
public class subjectmarkas {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter subject1 marks");
	double subject1=sc.nextDouble();
	System.out.println("enter subject2 marks");
	double subject2=sc.nextDouble();
	System.out.println("enter subject3 marks");
	double subject3=sc.nextDouble();
	System.out.println("enter subject4 marks");
	double subject4=sc.nextDouble();
	System.out.println("enter subject5 marks");
	double subject5=sc.nextDouble();
	double sum=subject1 +subject2+subject3+subject4+subject5;
	double percentage=sum/5;
	String Grade=null;
	if(percentage>=90&&percentage<=100) {
		System.out.println("GRADE-A");
	}else if(percentage>80&& percentage<90) {
		System.out.println("GRADE-B");
	}else if(percentage>70&&percentage<80) {
		System.out.println("GRADE-C");
	}else if(percentage>=60&&percentage<=70) {
		System.out.println("GRADE-D");
	}else {
		System.out.println("fail");
	}
	System.out.println("total marks:"+sum);
	System.out.println("percentage:"+ percentage);
	System.out.println("GRADE:"+ Grade);

	}

}
