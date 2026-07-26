package com.ifelsepractice;
import java.util.Scanner;
public class greater {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter  value1");
	int value1=sc.nextInt();
	
	System.out.println("enter value2");
	int value2 = sc.nextInt();
	
	if(value1  > value2) {
		System.out.println( value1 +"greater :");
		
	}else {
		System.out.println(value2 +"greater");
	}

	}

}

