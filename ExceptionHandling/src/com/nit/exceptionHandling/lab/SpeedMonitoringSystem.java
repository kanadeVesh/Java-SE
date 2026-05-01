package com.nit.exceptionHandling.lab;
import java.util.Scanner;
public class SpeedMonitoringSystem {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the distance");
	int distance=sc.nextInt();
	System.out.println("Enter the time");
	int time=sc.nextInt();
	try {
		System.out.println("Total speed required to cover the distance is "+distance/time);
	}
	catch(ArithmeticException ae) {
		System.out.println("Time cannot be zero enter valid time cannot compute speed");
	}
}
}
