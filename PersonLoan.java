package com.project;

import java.util.Scanner;

public class PersonLoan  extends Loan{
	
	
	void getPersonalLoanDocumentinfo() {
		System.out.println("All  person loan document verify successfully!!!");
	}
	
	public static void main(String[] args) {
		
		System.out.println("Welcome Vcube Banking Personal Banking");
		
		PersonLoan p=new PersonLoan();
		double sal=p.getSalaryInfo();
		int cs=p.getCibilScore();
		int age=p.getCustomerAge();
		
		if(sal>=700000.00 &&cs>=750 && age>=22) {

			System.out.println("Heartly congragulation your loan approved");
			System.out.println("Your loan rate of intrest is:"+p.getLoanROI());
			System.out.println("please enter your address details :");
			System.out.println(p.getAddressInfo());
			p.getPersonalLoanDocumentinfo();
		}
		else {
			System.out.println("Sorry");
		}
	}

}
