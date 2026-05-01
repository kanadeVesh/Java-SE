package com.nit.streamAPI;

import java.util.Arrays;
import java.util.List;

/*
 WAP  to create a list of products ,each product has name,id,price.
 there may be chance that product are added into the list with same id.
 Filter out the unique products and display them
 */
public class mainClass12 {
   public static void main(String[] args) {
	List<Product> products=Arrays.asList(
			new Product("Laptop",101,23444),
			new Product("Mobile",101,34544),
			new Product("Ambulance",103,5432),
			new Product("Earphones",104,1500)
			);
	
	
}

}
class Product{
	String name;
	int id;
	double price;
	public Product(String name, int id, double price) {
		super();
		this.name = name;
		this.id = id;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Product [name=" + name + ", id=" + id + ", price=" + price + "]";
	}
	
	
	
}
/*
 
 */
