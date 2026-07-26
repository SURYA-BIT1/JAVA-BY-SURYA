package com.ifelsepractice;
import java.util.Scanner;
public class upperlowercase {

	private static String uppercase;

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a char");
char ch=sc.next().charAt(0);

if(ch >='A' && ch <='Z'){
	System.out.println("given value is uppercase");
}else {
	System.out.println("given value is lowercase");
}
	}

}
