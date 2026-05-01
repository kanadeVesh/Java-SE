package com.nit.streamAPI;

import java.util.stream.Stream;

//create a stream with no elements 
//empty(): returns a empty stream
public class MainClass3 {
public static void main(String[] args) {
	Stream stream =Stream.empty();
	System.out.println("Empty stream is created");
	System.out.println("No. of elements: "+stream.count());
	
}
}
