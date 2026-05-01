package com.nit.amazon;

import java.util.ArrayList;
import java.util.Scanner;

public class MainClass {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	ProductCatalog productCatalog=new ProductCatalog();
	ArrayList<Product> p=new ArrayList<Product>();

	System.out.println(
"""
			===== AMAZON MINI SYSTEM =====
1. Add Product
2. View Products
3. Add to Cart
4. Remove from Cart
5. View Cart
6. Checkout
7. View All Orders
8. View Unique Customers
9. View Recommended Products (Sorted)
10. Exit
""");
	
	loop:while(true) {
		String s="";
		System.out.println("Enter your Choice");
		int choice=sc.nextInt();
		switch(choice) {
		case 1: productCatalog.addProduct(p);
		System.out.println("Do you want to continue y/n");
		s=sc.next();
		if(s.equalsIgnoreCase("N")) {
			break loop;
		}
		break;
		case 4:productCatalog.removeProduct(p);
		System.out.println("Do you want to continue y/n");
		 s=sc.next();
		 if(s.equalsIgnoreCase("N")) {
				break loop;
			}
		break;
		case 2: productCatalog.displayList(p);
		System.out.println("Do you want to continue y/n");
		 s=sc.next();
		 if(s.equalsIgnoreCase("N")) {
				break loop;
			}
		}
	}
	
}
}
