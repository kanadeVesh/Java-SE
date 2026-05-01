package com.nit.functionalInterface.lab;

import java.util.Scanner;

public class AddNums {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter 2  numbers for addition");
	int a=sc.nextInt();
	int b=sc.nextInt();
	
	AddNumbers n=(num1,num2)-> num1+num2;
	System.out.println("Addition of "+a+" and "+b+" : "+n.add(a, b));
	sc.close();
}
}

@FunctionalInterface
interface AddNumbers{
	int add(int a, int b);
}
