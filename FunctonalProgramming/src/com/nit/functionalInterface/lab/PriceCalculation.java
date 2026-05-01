package com.nit.functionalInterface.lab;
import java.util.function.Function;
public class PriceCalculation {
 public static void main(String[] args) {
	double price=25000;
	
	Function <Double,Double> f=(n)-> n*0.18+n;
	System.out.println("total price with 18% gst : "+f.apply(price));
}
}


