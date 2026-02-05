package com.project;

import java.util.Scanner;

public class Loan {

	Scanner s=new Scanner(System.in);
	double getSalaryInfo(){
		System.out.println("Enter your salary");
		double salary=s.nextDouble();
		return salary;
		
	}
	
	String getAddressInfo() {
		
		String address="";
		System.out.println("Enter your platno:");
		String flateno=s.next();
		System.out.println("Enter your street:");
		String street=s.next();
		System.out.println("Enter your city");
		String city=s.next();
		System.out.println("Enter your state");
		String state=s.next();
		System.out.println("Enter your pin");
		long pin=s.nextLong();
		address="Flat no: "+flateno+":::"+"Street"+street+"::::"+"City: "+city+":::"+"State: "+state+":::"+"Pin: "+pin;
		
		return address;
		
	}
	double getLoanROI(){
		double roi=10.5;
		return roi;
		
	}
	int getCibilScore() {
		System.out.println("Enter your cibil score");
		int cibil=s.nextInt();
		return cibil;
	}
     
	int getCustomerAge() {
		System.out.println("Enter your age");
		int age=s.nextInt();
		return age;
	}
}
