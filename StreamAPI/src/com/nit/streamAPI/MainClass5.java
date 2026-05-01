package com.nit.streamAPI;

import java.util.stream.Stream;

//Write a program to generate first 5 even number and display

//iterate (final T seed,final UnaryOperator<T> f):
//Returns an infinite sequential order of stream
public class MainClass5 {
public static void main(String[] args) {
	Stream<Integer> stream=Stream.iterate(200000000, n->n+1000000000);
	stream.forEach(System.out::println);
	
}
}
