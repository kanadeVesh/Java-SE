package com.nit.functionalInterface.practice;
import java.util.Scanner;
import java.util.function.Predicate;
public class CheckStringContains {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the word");
	String word=sc.nextLine();
	
	Predicate <String> p=(str)->str.contains("a");
	System.out.println(word+" contains a : "+p.test(word));
	sc.close();
}
}
