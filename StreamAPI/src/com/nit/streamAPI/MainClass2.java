package com.nit.streamAPI;

import java.util.stream.Stream;

//write a program to create a stream with one element use terminal operation for each method that triggers the pipeline and display the elements
//WAP to create a stream with several elements
public class MainClass2 {
	//of (T... t): returns a stream of several elements
	public static void main(String[] args) {
		Stream<String> stream=Stream.of("apple","banana","Kiwi","Grape");
		stream.forEach(System.out::println);
	}

}
