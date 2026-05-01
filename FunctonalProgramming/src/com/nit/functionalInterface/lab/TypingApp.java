package com.nit.functionalInterface.lab;

import java.util.Scanner;

public class TypingApp {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the String to convert");
	String str=sc.nextLine();
	
	ConvertText t=(s)-> str.toUpperCase();
	System.out.println("UpperCase of "+str+" : "+t.convert(str));
	sc.close();
	
}
}

@FunctionalInterface
interface ConvertText{
	String convert(String str);
}