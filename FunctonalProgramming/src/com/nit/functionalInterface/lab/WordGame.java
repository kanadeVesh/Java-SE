package com.nit.functionalInterface.lab;

import java.util.Scanner;

public class WordGame {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a word");
	String s=sc.nextLine();
	
	WordLength w=(word)-> word.length();
	System.out.println("Length of "+s+" : "+w.length(s));
	sc.close();
}
}

@FunctionalInterface
interface WordLength{
	int length(String word);
}
