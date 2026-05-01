package com.nit.functionalInterface;
import java.util.function.Predicate;
import java.util.Scanner;
public class Q1 {

	 public static void main(String[] args) {
		 Scanner sc =new Scanner(System.in);
		 System.out.println("Enter the number to check even or odd");
		 int num=sc.nextInt();
		Predicate <Integer> p=(n)-> n%2==0;
		
		System.out.println(num+" is even. "+p.test(num));
		sc.close();
	}
}
