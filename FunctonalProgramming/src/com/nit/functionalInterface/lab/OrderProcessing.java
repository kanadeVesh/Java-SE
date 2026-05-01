package com.nit.functionalInterface.lab;
import java.util.function.Predicate;
public class OrderProcessing {
   public static void main(String[] args) {
	Order []order= {new Order("Laptop",100000),new Order("TV",12000),new Order("Bulb",120),new Order("Car",1000000)};
	
	Predicate<Order> p=(obj)->obj.getPrice()>10000;
	for(Order o :order) {
		if(p.test(o)==true)System.out.println(o);
	}
}
}

class Order{
	private String pName;
	private double price;
	
	Order(String pName,double price){
		this.pName=pName;
		this.price=price;
	}

	public String getpName() {
		return pName;
	}

	public void setpName(String pName) {
		this.pName = pName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "[pName=" + pName + ", price=" + price + "]";
	}
	
	
}
