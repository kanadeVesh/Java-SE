package com.nit.functionalInterface.practice;

import java.util.function.Function;

public class FunctionalQ2 {
public static void main(String[] args) {
	double n=23.2;
	
	Function <Double,Double> f=(num)-> num*num*num;
	System.out.println("cube is: "+f.apply(n));
}
}
