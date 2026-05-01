package com.nit.exceptionHandling.lab;

public class Main3 {
public static void main(String[] args) {
	String str="abcd";
	try {
		System.out.println(str.charAt(5));
	}
	catch(StringIndexOutOfBoundsException e) {
		System.out.println("StringIndexOutOfBoundsException");
	}
}
}
