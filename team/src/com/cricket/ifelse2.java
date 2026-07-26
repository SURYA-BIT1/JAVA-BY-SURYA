package com.cricket;
import java.util.Scanner;
public class ifelse2 {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("enter your marks");
 int marks=sc.nextInt();
 if(marks>100 || marks<0) {
	 System.out.println("ERROR");
 }
 if(marks>=90) {
System.out.println("Grade-A");
	}else if(marks>=70) {
		System.out.println("Grade-B");
	}else if (marks>=60) {
		System.out.println("Grade-c");
	}else if (marks>=50) {
		System.out.println("Grade-D");
	}else {
		System.out.println("Fail");
	}
	}

}
