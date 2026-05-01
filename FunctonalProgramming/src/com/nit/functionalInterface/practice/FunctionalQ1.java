package com.nit.functionalInterface.practice;

import java.util.function.Function;

public class FunctionalQ1 {
public static void main(String[] args) {
	int n=10;
	
	Function<Integer,Integer> f=(num)-> num*num;
	System.out.println("Square is :"+f.apply(n));
}
}
