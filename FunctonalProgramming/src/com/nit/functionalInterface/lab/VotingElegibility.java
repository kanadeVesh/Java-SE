package com.nit.functionalInterface.lab;

import java.util.Scanner;

public class VotingElegibility {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your age");
	int a=sc.nextInt();
	
	CheckAge c=(age)-> age>=18;
	System.out.println("Is eligible: "+ c.check(a));
	sc.close();
	
	
}
}

@FunctionalInterface
interface CheckAge{
	boolean check(int age);
}
