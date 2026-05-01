package com.nit.exceptionHandling;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Numerator");
		int n=sc.nextInt();
		System.out.println("Enter denominator");
		int d=sc.nextInt();
		int p=0;
		try {
			p=n/d;
		}
		catch(ArithmeticException e) {
			System.err.println("Warning!!! dont divide number by zero");
			System.exit(0);
		}
		System.out.println("Product is"+p);
		sc.close();
	}
}
