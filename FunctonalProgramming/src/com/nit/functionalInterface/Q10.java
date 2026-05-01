package com.nit.functionalInterface;
import java.util.Scanner;
import java.util.function.Function;
public class Q10 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter string and index");
	int i=sc.nextInt();
	sc.nextLine();
	String str=sc.nextLine();
	Function<String,Character> f=(s)-> s.charAt(i);
	System.out.println("Character at index "+i+ " in "+str+" : "+f.apply(str));
	sc.close();
}
}
