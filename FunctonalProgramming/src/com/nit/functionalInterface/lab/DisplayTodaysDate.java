package com.nit.functionalInterface.lab;

public class DisplayTodaysDate {
public static void main(String[] args) {
	ShowDate d=()-> System.out.println("tuesday");
	d.display();
}
}

@FunctionalInterface
interface ShowDate{
	void display();
}