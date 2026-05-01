package com.nit.exceptionHandling.lab;
import java.util.Scanner;
public class StudentMarksViewer {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter students marks");
	int []marks=new int[5];
	for(int i=0;i<marks.length;i++) {
		marks[i]=sc.nextInt();
	}
	System.out.println("Enter index");
	int index=sc.nextInt();
	
	try {
		System.out.println("Marks of student "+index+" is "+marks[index]);
	}catch(ArrayIndexOutOfBoundsException e) {
		System.err.println("Invalid student index.");
	}
}
}
