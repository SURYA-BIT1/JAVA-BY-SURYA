package com.cricket;

public class bank {
	static  int nextbankaccount=1001;
	int accountno;
	String customername;
	double balance;
	
	bank(String customername,double balance){
		this.accountno=nextbankaccount++;
		this.customername=customername;
		this.balance=balance;
	}
	void display() {
		System.out.println("ACCOUNT NUMBER:"+accountno);
		System.out.println("CUSTOMER NAME:"+customername);
		System.out.println("ACCOUNT BALANCE:"+ balance);
		System.out.println("*********************************************");
	}

	public static void main(String[] args) {
		bank b=new bank("surya",30000);
		bank b1=new bank("yash",30000);
		bank b2=new bank("rapo",30000);
		b.display();
		b1.display();
		b2.display();

	}

}
