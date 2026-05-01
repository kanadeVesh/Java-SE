package com.nit.functionalInterface.lab;
import java.util.Scanner;
public class PrintUserName {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your name: ");
	String str=sc.nextLine();
	
	PrintName p=(name)->System.out.println("Name: "+name);
	p.display(str);
	sc.close();
}
}

interface PrintName{
	void display(String name);
}
