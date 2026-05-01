package com.nit.exceptionHandling.lab;
import java.util.Scanner;
public class PasswordCharacterMaskViewer {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your password");
	String pw=sc.nextLine();
	 
	try {
		System.out.println("3rd character is: "+pw.charAt(3));
	}
	catch(StringIndexOutOfBoundsException e){
		System.err.println("Password too short to fetch 3rd character.");
	}
}
}
