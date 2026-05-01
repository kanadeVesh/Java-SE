package com.nit.functionalInterface;

import java.util.Arrays;
import java.util.Comparator;

public class ProductSorting {
	public static void print(Product[] p) {
		for(Product product: p) {
	    	System.out.println(product);
	    }
	}
public static void main(String[] args) {
	
	Product p1 = new Product(101, "Laptop", 55000.0, 4.5);
    Product p2 = new Product(102, "Smartphone", 55000.0, 4.2);
    Product p3 = new Product(103, "Headphones", 1500.0, 4.0);
    Product p4 = new Product(104, "Keyboard", 900.0, 3.8);
    Product p5 = new Product(105, "Monitor", 12000.0, 4.4);
    Product[]p= {p1,p2,p3,p4,p5};
    
    //Sort by product name
    System.out.println("Sorted by name:\n");
    Comparator<Product> sortByProductname=Comparator.comparing(pro->pro.productName);
    Arrays.sort(p,sortByProductname);
    print(p);
  //Sort by product name
    System.out.println("Sorted by Price:\n");
    Comparator<Product> sortByProductPrice=Comparator.comparing(pro->pro.price);
    Arrays.sort(p,sortByProductPrice);
    print(p);
    //sort by product Rating
    System.out.println("Sorted by Rating:\n");
    Comparator<Product> sortByProductRating=Comparator.comparing(pro->pro.rating);
    sortByProductRating.reversed();
    Arrays.sort(p,sortByProductPrice);
    print(p);
  //sort by product Rating
    System.out.println("Sorted multi-Level:\n");
    Comparator<Product> multilevel=sortByProductPrice.thenComparing(sortByProductPrice);
    
    Arrays.sort(p,multilevel);
    print(p);
    
}
}

class Product{
	int productId;
	String productName;
	double price;
	double rating;
	public Product(int productId, String productName, double price, double rating) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.rating = rating;
	}
	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", price=" + price + ", rating="
				+ rating + "]";
	}
	
	
	
}
