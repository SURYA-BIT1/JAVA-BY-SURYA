package com.ifelsepractice;
import java.util.Scanner;
public class both5and7 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
System.out.println("enter a numner");
int num=sc.nextInt();
if(num %3==0 & num%7==0) {
	System.out.println("divisible by both 3 and 7");
}else {
	System.out.println("not divisible by both 3 and 7");
}
	}

}
