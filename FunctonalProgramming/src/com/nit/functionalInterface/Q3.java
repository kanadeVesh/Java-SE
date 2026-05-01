package com.nit.functionalInterface;
import java.util.function.Predicate;
public class Q3 {
  public static void main(String[] args) {
	 Predicate <Integer> p=(n)-> n>=0;
	 System.out.println("Number is positive: "+p.test(1));
}
}
