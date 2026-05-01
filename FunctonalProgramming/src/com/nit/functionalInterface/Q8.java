package com.nit.functionalInterface;
import java.util.function.Function;
import java.util.Scanner;
public class Q8 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your string");
	String str=sc.nextLine();
	Function <String,String> f=(s)->s.toUpperCase();
	System.out.println("UpperCase of "+str+" : "+f.apply(str));
	sc.close();
}
}
