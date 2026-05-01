package com.nit.exceptionHandling.lab;
import java.util.Scanner;
public class ElectricityBillSplitter {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter total Bill Amount to be split");
	int totalBill=sc.nextInt();
	System.out.println("Enter number of Roomates");
	int num=sc.nextInt();
	
	try {
		System.out.println("Each person has to pay: "+totalBill/num);
	}
	catch(ArithmeticException ae) {
		System.out.println("Number of room mates cant be zero");
	}
}
}
