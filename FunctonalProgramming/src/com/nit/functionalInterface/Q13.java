package com.nit.functionalInterface;

import java.util.function.Consumer;

public class Q13 {
public static void main(String[] args) {
	int n=10;
	
	Consumer<Integer> c=(num)->{if(num>0)System.out.println(num+" is Positive");
	                            else System.out.println("Negative");};
	c.accept(n);

}
}
