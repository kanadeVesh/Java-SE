package com.nit.functionalInterface.practice;
import java.util.function.Predicate;
import java.util.Scanner;
public class checkNumber {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int n=sc.nextInt();
	Predicate<Integer> p=(num)-> num%2==0;
	if(p.test(n)==true) System.out.println("Number is positive");
	else System.out.println("Number is negative");
	sc.close();
}
}
