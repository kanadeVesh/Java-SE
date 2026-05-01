package com.nit.map;

import java.util.HashMap;
import java.util.Map;

public class bankTransaction {
public static void main(String[] args) {
	Map<String,String> response=new HashMap<String,String>();
	response.put("TNX_001", "Insufficient Funds");
	response.put("TNX_002", "Incorrect Credentials");
	response.put("INV_TXN", "Invalid Transaction");
	
	String serverResponse="TNX_005";
	
	System.out.println("User perform some transaction"+"\nis failed then,got a server response: "+serverResponse);
	System.out.println("Reason for transaction failure: "+ response.getOrDefault(response, "Invalid Transaction"));
}
}
