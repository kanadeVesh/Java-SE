package com.nit.functionalInterface.lab;

public class GreetingMessage {
public static void main(String[] args) {
	
	Greet greet=()->System.out.println("Hello welcome to java Programming");
	greet.sayhello();
}
}

@FunctionalInterface
interface Greet{
	void sayhello();
}
