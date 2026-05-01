package com.nit.exceptionHandling.lab;

public class Main1 {
   public static void main(String[] args) {
	Object obj=new String("Shreyash");
	try {
		Integer i=(Integer)obj;
		System.out.println(i);
	} catch (ClassCastException e) {
		System.out.println("ClassCastException occur");
	}
}
}
