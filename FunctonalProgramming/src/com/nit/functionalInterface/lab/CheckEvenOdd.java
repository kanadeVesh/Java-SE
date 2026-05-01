package com.nit.functionalInterface.lab;

public class CheckEvenOdd {
public static void main(String[] args) {
	Check c=(num)-> num%2==0;
	System.out.println("Given number is even:"+c.isEven(223));
}
}

interface Check{
	boolean isEven(int num);
}
