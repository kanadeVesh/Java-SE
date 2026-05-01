package com.nit.streamAPI;

import java.util.stream.Collectors;
import java.util.stream.Stream;

//write a program to create a stream of names of your friends,filter out the names starting with a then display the filtered stream
public class MainClass6 {
public static void main(String[] args) {
	Stream<String> names=Stream.of("Akash","Bobby","Chinu","David","Anjali","Dev","Raj","Akash");
	//names.filter(str->str.startsWith("A")).forEach(System.out::println);
	
	names.filter(str->str.startsWith("A")).collect(Collectors.toList());
}
}
//difference between string,stringbuilder,string buffer