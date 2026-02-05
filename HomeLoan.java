package com.project;

import java.util.Scanner;

public class HomeLoan extends Loan {
	
	void getHomeLoanDocumentinfo() {
		System.out.println("All home loan document verify successfully!!!");
	}
	@Override
	double getLoanROI() {
		double roi=8.5;
		return roi;
	}
	
	public static void main(String[] args) {
		
		System.out.println("Welcome Vcube Banking Home Loan");
		//
		HomeLoan p=new HomeLoan();
		double sal=p.getSalaryInfo();
		int cs=p.getCibilScore();
		int age=p.getCustomerAge();
		//parent class functionality
		Loan l1=new HomeLoan();
		
		if(sal>=500000.00 &&cs>=700 && age>=22) {

			System.out.println("Heartly congragulation your loan approved");
			System.out.println("Your loan rate of intrest is:"+p.getLoanROI());
			System.out.println("please enter your address details :");
			System.out.println(p.getAddressInfo());
			p.getHomeLoanDocumentinfo();
		}
		else {
			System.out.println("Sorry");
		}
	}

}
