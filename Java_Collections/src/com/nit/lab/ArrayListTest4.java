package com.nit.lab;

import java.util.ArrayList;

public class ArrayListTest4 {
    public static void main(String[] args) {
		//ArrayList<String> shoppingList=new ArrayList<String>();
    	GroceryListManager shoppingList=new GroceryListManager();
    	shoppingList.addItem("Milk");
    	shoppingList.addItem("Eggs");
    	shoppingList.addItem("Butter");
    	shoppingList.displayList();
    	System.out.println("After removing egg");
    	shoppingList.removeItem("Eggs");
    	shoppingList.displayList();
    	System.out.println("After replacing  index 1 with bread");
    	shoppingList.replaceItem(1, "Bread");
    	shoppingList.displayList();

    	

	}
}

class GroceryListManager{
	private ArrayList<String>groceryList=new ArrayList<String>();
	
	public void addItem(String item) {
		groceryList.add(item);
	}
	
	public int getItemCount(String item) {
		return groceryList.indexOf(item);
	}
	
	public void removeItem(String item) {
		groceryList.remove(item);
	}
	
	public void replaceItem(int index,String newItem) {
		groceryList.set(index, newItem);
	}
	
	public void displayList() {
		groceryList.forEach(System.out::println);
	}
}
