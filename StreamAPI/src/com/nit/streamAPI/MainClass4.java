package com.nit.streamAPI;

import java.util.stream.Stream;

//write a program to create 2 different stream f elements and merge them and display all
//concat(Stream a,Stream b): use to merge two streams into one stream
public class MainClass4 {
public static void main(String[] args) {
	Stream<Integer> stream=Stream.of(1,2,3,4,5,6,6,7);
	Stream<Integer> stream2=Stream.of(8,9,10,11,12,13,14,15);
	
	Stream.concat(stream, stream2).forEach(System.out::println);
	
}
}
