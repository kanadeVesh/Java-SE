package com.nit.exceptionHandling.lab;
import java.util.Scanner;
public class ReverseCharacterAccess {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	 System.out.println("Enter a string");
	 String str=sc.next();
	 System.out.println("Enter reverse index");
	 int index=sc.nextInt();
	 
	 try {
		 int charIndex=str.length() - index-1;
		 System.out.println(str.charAt(charIndex));
	 }
	 catch(StringIndexOutOfBoundsException e) {
		 System.out.println("Invalid reverse index. Please try again");
	 }
}
}
