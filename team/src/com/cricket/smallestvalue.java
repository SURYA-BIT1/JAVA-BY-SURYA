package com.cricket;

public class smallestvalue {

	public static void main(String[] args) {
	int a=5;
	int b=10;
	int c=30;
	
	int smallest=(a<b)?((a<c)?a:c):((b<c)?b:c);
	System.out.println("smallest value: " +smallest);

	}

}
