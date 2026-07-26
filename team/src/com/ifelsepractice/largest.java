package com.ifelsepractice;
import java.util.Scanner;
public class largest {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
System.out.println("enter value1");
 int a=sc.nextInt();
 
 System.out.println("enter value2");
 int b=sc.nextInt();
 
 System.out.println("enter value3");
 int c=sc.nextInt();
 
 if(a>b&& a>c) {
	 System.out.println("value 1 is larger");
 }else if(b>a && b>c) {
	 System.out.println("value 2 is larger");
 }else
	 System.out.println("value 3 is larger");
 
 
 
	}

}
