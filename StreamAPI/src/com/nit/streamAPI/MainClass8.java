package com.nit.streamAPI;

import java.util.stream.Stream;

//write a program to generate stream of multiple names and display them

public class MainClass8 {
public static void main(String[] args) {
	Stream<String >names= Stream.of("Shreyash","Yash","vedant","Vesh");
	names.forEach(System.out::println);
	/*
	of()= use to create a stream from elements.
	 */
}
}
