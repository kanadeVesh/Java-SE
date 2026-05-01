package com.nit.functionalInterface;

import java.util.Scanner;
import java.util.function.Predicate;

public class Q4 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your password");
	String pwd=sc.nextLine();
	Predicate <String> p=(password)-> password.length()>8;
	System.out.println("Length is more than 8 "+p.test(pwd));
	sc.close();
}
}

