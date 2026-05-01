package com.nit.functionalInterface;
import java.util.function.Predicate;
import java.util.Scanner;
public class Q2 {
  public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter a sentence to check whether it contains java: ");
	String str= sc.nextLine();
	  Predicate <String> p=(n)-> n.contains("java");
	  System.out.println("Java is present "+p.test(str));
	  sc.close();
}
}
