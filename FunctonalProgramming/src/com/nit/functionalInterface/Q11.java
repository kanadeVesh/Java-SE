package com.nit.functionalInterface;
import java.util.function.Function;
import java.util.Scanner;
public class Q11 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your upi");
	String upi=sc.nextLine();
	
	Function <String,String> f=(s)-> s.substring(s.indexOf('@'));
	System.out.println("Domain for upi is entered: "+f.apply(upi));
	sc.close();
}
}
