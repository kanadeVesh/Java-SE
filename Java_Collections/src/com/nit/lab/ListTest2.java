package com.nit.lab;

import java.util.ArrayList;
import java.util.List;

public class ListTest2 {
public static void main(String[] args) {
	List<String> partacipants=new ArrayList<String>();
	partacipants.add("Riya");
	partacipants.add("sam");
	partacipants.add("Sonali");
	partacipants.add("Swati");
	partacipants.add("Tanu");
	
	System.out.println("Name Of participants:");
	partacipants.forEach(System.out::println);
	System.out.println("Number of participants: ");
	System.out.println(partacipants.size());
}
}
