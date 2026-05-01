package com.nit.exceptionHandling.lab;

/*
 7. write a program to demonstrate exception chaining. create one exception that is caused by another and
show how the original exception can be retrieved using getCause().
 
 */


public class Test1 {

	public static void main(String[] args) {
		try {
			method1();
		} catch (Exception e) {
			System.out.println("Caught exception: " + e.getMessage());
			System.out.println("Original cause: " + e.getCause());
		}
	}

	public static void method1() throws Exception {
		try {
			method2();
		} catch (Exception e) {
			throw new Exception("Exception in method1", e);
		}
	}

	public static void method2() throws Exception {
		throw new Exception("Original exception in method2");
	}
}
