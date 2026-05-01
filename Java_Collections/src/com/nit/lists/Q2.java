package com.nit.lists;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Q2 {
public static void main(String[] args) {
	List<Integer> nums=new ArrayList<Integer>();
	nums.add(11);
    nums.add(20);
    nums.add(33);
    nums.add(40);
	
	Iterator<Integer> itr=nums.iterator();
	
	while(itr.hasNext()) {
		Integer i=itr.next();
		if(i%2!=0) {
			itr.remove();
		}
	}
	System.out.println(nums);
}
}
