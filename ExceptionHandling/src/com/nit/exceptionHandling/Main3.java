package com.nit.exceptionHandling;

import java.util.Scanner;

public class Main3 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a string");
	String str=sc.next();
	
	try {
		int i=Integer.parseInt(str);
		System.out.println(i);
	}
	catch(NumberFormatException e) {
		System.err.println("You have entered invalid number.Try again");
	}
	sc.close();  
}
}
