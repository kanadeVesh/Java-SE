package com.nit.streamAPI;
import java.util.stream.Stream;

public class MainClass1 {
public static void main(String[] args) {
	Stream<String> stream=Stream.of("Shreyash");
	stream.forEach(System.out::println);
}
}
