package com.nit.functionalInterface.practice;

import java.util.function.Function;

public class FunctionQ3 {
public static void main(String[] args) {
	int n=10;
	
	Function<Integer,Integer> f=(num)-> num+5;
	
	System.out.println(f.apply(n));
}
}
