package com.cricket;

public class camparison {

	public static void main(String[] args) {
		int a=10;
		int b=100;
		System.out.println(a==b);
		String name1=("surya");
		String name2=("surya");
		System.out.println(name1==name2);
String name3=new String("surya");
//System.out.println(name2==name3);
String name4=("Surya");
System.out.println(name3.equals(name4));

System.out.println(name2.equalsIgnoreCase(name4));
	}

}
