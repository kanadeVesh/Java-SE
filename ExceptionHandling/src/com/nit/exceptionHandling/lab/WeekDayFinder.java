package com.nit.exceptionHandling.lab;

public class WeekDayFinder {
public static void main(String[] args) {
	String []weeks= {"Mon","tuesday","Wednesday","Thursday","Friday","Saturday","sunday"};
	int day=37;
	
	try {
		System.out.println(weeks[day]);
	}
	catch(ArrayIndexOutOfBoundsException e) {
		System.err.println("Enter valid day");
	}
}
}
