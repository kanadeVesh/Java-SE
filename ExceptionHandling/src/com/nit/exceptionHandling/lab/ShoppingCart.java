package com.nit.exceptionHandling.lab;

public class ShoppingCart {
public static void main(String[] args) {
	int []price= {222,33,44};
	
	int index=4;
	
	try {
		price[index]=23;
		System.out.println("Price updated");
	}
	catch(ArrayIndexOutOfBoundsException e) {
		System.err.println("Invalid cart location. Item does not exists");
	}
}
}
