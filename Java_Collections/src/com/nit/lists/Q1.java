package com.nit.lists;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Q1 {
public static void main(String[] args) {
	List<Integer> nums=new ArrayList<Integer>();
	nums.add(30);
	nums.add(20);
	nums.add(10);
	nums.add(40);
	nums.add(80);
	nums.add(60);
	
	System.out.println("orignal nums"+nums);
	
	//collections.sort()
         Collections.sort(nums);
         System.out.println("sorted in asc: "+nums);
         
         Collections.reverse(nums);
         System.out.println("sorted in desc: "+nums);
}
}
