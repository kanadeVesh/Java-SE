package com.nit.zomato;

import java.util.HashMap;
import java.util.Map;

public class ZomatoCart {
public static void main(String[] args) {
	Map<String, Double> cart=new HashMap<String,Double>();
	cart.put("Hyd Biryani", 180.0);
	cart.put("Kaju Panner", 260.0);
	cart.put("garlic Naan", 60.0);
	cart.put("coke", 40.0);
	
System.out.println("Food items added into cart: ");
System.out.println(cart);

cart.remove("coke");
System.out.println("Food item after update");
System.out.println(cart);

double totalBill=0.0;

System.out.println("====================Invoice=============");
//retireve each entry from a map by using entrySet() and forEach 

for(Map.Entry<String, Double> e: cart.entrySet()) {
	System.out.println(e.getKey()+": \t Rs."+e.getValue());
	totalBill+=e.getValue();
}
System.out.println("=========Total bill==========");
System.out.println("Total bill:"+totalBill);
}
}
