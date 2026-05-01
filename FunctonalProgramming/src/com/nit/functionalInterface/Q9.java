package com.nit.functionalInterface;
import java.util.Scanner;
import java.util.function.Function;
public class Q9 {
public static void main(String[] args) {
	Function <Integer,Integer> f=(num)-> num*num;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number:");
	int n=sc.nextInt();
	
	System.out.println("Square of "+n+" : "+f.apply(n));
	sc.close();
}
}
