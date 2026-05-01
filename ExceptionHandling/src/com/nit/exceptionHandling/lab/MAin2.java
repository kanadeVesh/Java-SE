package com.nit.exceptionHandling.lab;
import java.util.Scanner;
public class MAin2 {
  public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 int size=sc.nextInt();
	 
	 
	 
	 try {
		 int arr[]=new int[size];
		 System.out.println("Size of array is "+arr.length);
	 }
	 catch(NegativeArraySizeException e) {
		 System.out.println("Invalid arry size. array size cant bhe negative");
	 }
  }
}
