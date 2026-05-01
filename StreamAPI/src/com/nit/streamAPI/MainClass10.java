package com.nit.streamAPI;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
 WAP to create a list of words. convert each one of them into uppercase and then display;
 */
public class MainClass10 {
public static void main(String[] args) {
	Stream<String> words=Stream.of("Luffy","Developer","RainBow","Six","Dabba Developer");
	List<String> upperCaseWords=words.map(word->word.toUpperCase()).collect(Collectors.toList());
	System.out.println(upperCaseWords);
	/*
	 map(): it is applied a given function to each element of the stream and returns a stream containing the transformed elements
	 */
}
}
