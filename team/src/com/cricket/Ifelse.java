package com.cricket;
import java.util.Scanner;

public class Ifelse {

	public static void main(String[] args) {
 Scanner sc=new Scanner(System.in);
 
	System.out.println("enter your age:");	
	int age=sc.nextInt();
	if(age>18) {
		System.out.println("you are eligible");
	}else {
		System.out.println("not eligible");
	}
		
		
	}

}
