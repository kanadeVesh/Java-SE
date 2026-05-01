package com.nit.amazon;

import java.util.ArrayList;
import java.util.Scanner;

public class ProductCatalog {
	static Scanner sc=new Scanner(System.in);
    public void addProduct(ArrayList<Product> p) {
    	System.out.println("Enter How many Products you want to add");
    	int n=sc.nextInt();
    	System.out.println("Enter products detail you want to add");
    	for(int i=0;i<=n;i++) {
    		System.out.print("Enter product id: ");
    		int id=sc.nextInt();
    		sc.nextLine();
    		System.out.print("Enter product name: ");
    		String name=sc.nextLine();
    		System.out.print("Enter product Categroy: ");
    		String category=sc.next();
    		System.out.print("Enter product Price: ");
    		double price=sc.nextDouble();
    		System.out.print("Enter product rating: ");
    		double rating=sc.nextDouble();
    		
    		Product product=new Product(id,name,category,price,rating);
    		p.add(product);
    		System.out.println();
    	}
    	System.out.println("Product successfully added");
    }
    
    public void removeProduct(ArrayList<Product> p) {
    	System.out.println("Enter product id for removal");
    	int id=sc.nextInt();
         p.removeIf(product->product.id==id);	
    }
    
    public void searchProduct(ArrayList<Product> p) {
    	System.out.println("Enter name of product you want to search");
    	String name=sc.nextLine();
    	p.stream().filter(product->product.name.equals(name)).forEach(System.out::println);
    }
    public void displayList(ArrayList<Product> p) {
    	System.out.println(p);
    }
}
class Product{
	int id;
	String name;
	String category;
	double price;
	double rating;
	
	Product(int id,String name,String category,double price,double rating){
		this.id=id;
		this.name=name;
		this.category=category;
		this.price=price;
		this.rating=rating;

	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", category=" + category + ", price=" + price + ", rating="
				+ rating + "]";
	}
	
	
}

