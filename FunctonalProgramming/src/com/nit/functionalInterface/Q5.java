package com.nit.functionalInterface;

import java.util.function.Predicate;
import java.util.Scanner;
public class Q5 {
public static void main(String[] args) {
	Predicate<Integer> p=(age)-> age>=18;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter age:");
	int age =sc.nextInt();
	System.out.println("person is eligible for DL:"+p.test(age));
	sc.close();
}
}
