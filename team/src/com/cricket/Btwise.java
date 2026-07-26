package com.cricket;

public class Btwise {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		System.out.println(a<b&&b>a);
		System.out.println(a>b&&b<a);
	
		System.out.println("*************bitwise and*************");
		System.out.println(1&1);
		System.out.println(0&0);
		System.out.println(0&1);
		System.out.println(true & true);
		System.out.println(true & false);
		System.out.println(false & true);
		System.out.println(false & false);
		
		System.out.println("*************numbers*************");
		System.out.println(64 & 48);
		System.out.println(65 & 18);
		
		System.out.println("********** bitwise or************");
		System.out.println(true | true);
		System.out.println(true | false);
		System.out.println(false | true);
		System.out.println(false | false);
		
		System.out.println("*************bitwise XOR*************");
		System.out.println(true ^ true);//1^1
		System.out.println(true ^ false);//1^0
		System.out.println(false ^ true);//0^1
		System.out.println(false ^ false);//0^0
		
		System.out.println("*************bitwise tilt ~ *************");
		System.out.println(~-10);//-(n+1)-->-10
		
	}

}
