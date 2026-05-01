package com.nit.uber;

import java.util.LinkedHashMap;
import java.util.Map;

public class UberSurge {
   public static void main(String[] args) {
	Map<String,Double> location=new LinkedHashMap<String,Double>();
	
	location.put("gachibowli", 200.0);
	location.put("Sec", 120.0);
	location.put("JNTU", 180.0);
	location.put("HiTechCity",150.0);
	
	for(Map.Entry<String, Double> e:location.entrySet()) {
		System.out.println(e.getKey()+": Rs."+e.getValue());
		
	}
	
	System.out.println("rain starts");
	System.out.println("Price surge 1.5x  time due to rain");
	
	location.replaceAll((loc,price)->price*1.5);
	
	System.out.println("prices after surge");
//	System.out.println(location);
	
	//for each method
	location.forEach((l,a)->System.out.println(l+": Rs."+a));
}
}
