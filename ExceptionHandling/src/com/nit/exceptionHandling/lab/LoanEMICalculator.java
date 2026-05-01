package com.nit.exceptionHandling.lab;
import java.util.Scanner;
public class LoanEMICalculator {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter loan amount");
	int loanAmount=sc.nextInt();
	System.out.println("Enter months");
	int months=sc.nextInt();
	
	try {
		System.out.println("EMI :"+loanAmount/months+" per months");
	}
	catch(ArithmeticException ae) {
		System.out.println("Months cant be zero enter valid months idiot");
	}
}
}
