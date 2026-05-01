package com.nit.lab;

import java.util.ArrayList;

public class ArrayList10 {
	public static void display(ArrayList<String> e) {
		if(e.isEmpty()) {
			System.out.println("No student enrolled");
		}else {
			System.out.println(e.get(0));
		}
	}
public static void main(String[] args) {
	ArrayList<String> s=new ArrayList<String>();
	
	display(s);
}
}
