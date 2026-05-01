package com.nit.streamAPI;

import java.util.List;
import java.util.stream.Collectors;

public class MainClass7 {
public static void main(String[] args) {
//of() was introduced in java 9 to make unmodifiable element
	List<String> courses=List.of("java","python","go");
	List<String> courseInUC=courses.stream().map(String::toUpperCase).collect(Collectors.toList());
	courseInUC.forEach(System.out::println);
}
}
