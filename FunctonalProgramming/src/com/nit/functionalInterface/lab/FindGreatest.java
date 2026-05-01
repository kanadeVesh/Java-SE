package com.nit.functionalInterface.lab;

import java.util.Scanner;

public class FindGreatest {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter 2 numbers to compare");
	int a=sc.nextInt();
	int b=sc.nextInt();
	
      CompareNumbers c=(num1,num2)-> (num1>num2)? num1 :num2;
      System.out.println("gretest of 2 is:"+c.greater(a, b));
      sc.close();
}
}

@FunctionalInterface
interface CompareNumbers{
	int greater(int a,int b);
}
