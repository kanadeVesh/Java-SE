package com.nit.lab;

import java.util.ArrayList;
import java.util.List;

public class ListTest1 {
public static void main(String[] args) {
	List<String> studentList=new ArrayList<String>();
	
	studentList.add("Swati");
	studentList.add("Sam");
	studentList.add("Sonam");
	
	System.out.println(studentList.contains("AngelPriya"));
}
}
