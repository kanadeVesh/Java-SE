package com.nit.lab;

import java.util.ArrayList;

public class ArrayListTest6 {
public static void main(String[] args) {
	ArrayList<String> shoppingList=new ArrayList<String>();
	shoppingList.add("Pen");
	shoppingList.add("Notebook");
	shoppingList.forEach(System.out::println);
	shoppingList.addLast("Pencil");
	System.out.println("\nAfter update\n");
	shoppingList.forEach(System.out::println);
	
}
}


