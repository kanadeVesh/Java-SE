package com.nit.functionalInterface.practice;

import java.util.Scanner;
import java.util.function.Predicate;

public class CheckNumInBetwn {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int n=sc.nextInt();
	
	Predicate<Integer> p=(num)-> num>10 && num<=20;
	System.out.println(n+" is between 10 and 20 "+p.test(n));
	sc.close();
}
}
