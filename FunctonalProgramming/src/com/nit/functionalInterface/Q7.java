package com.nit.functionalInterface;

import java.util.function.Function;

public class Q7 {
public static void main(String[] args) {
	
	String str="Minion eats Banana";
	
	Function <String,Integer> f=(s)-> s.length();
	System.out.println("Length of "+str+ " : "+f.apply(str));
}
}
