package com.nit.exceptionHandling.lab;
import java.util.Scanner;
public class NameInitialFinder {
 public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter full Name");
	 String name=sc.next();
	 System.out.println("Enter index");
	 int index=sc.nextInt();
	 
	 try {
		 System.out.println("Char at index "+index+" : "+name.charAt(index));
	 }
	 catch(StringIndexOutOfBoundsException e) {
		 System.err.println("Invalid position. Index is outside the name length.");
	 }
 }
}
