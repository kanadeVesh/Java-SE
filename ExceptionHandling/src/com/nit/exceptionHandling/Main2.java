package com.nit.exceptionHandling;

import java.util.Scanner;

public class Main2 {
public static void main(String[] args) {
	int []arr= {1,2,3};
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the index");
	int index=sc.nextInt();
	try {
		for(int i=0;i<arr.length;i++) {
		System.out.println(arr[index]);
		}
	}
	catch(ArrayIndexOutOfBoundsException e) {
	 System.err.println("Warning!! Access beyond index of array .Try again");
	}
	sc.close();
}
}
