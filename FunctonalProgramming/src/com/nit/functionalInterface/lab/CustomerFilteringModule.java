package com.nit.functionalInterface.lab;

import java.util.function.Predicate;

public class CustomerFilteringModule {
public static void main(String[] args) {
	Customer []customer={ new Customer("Alice", 720),new Customer("Bob", 680),new Customer("Carol", 750)};
	
	Predicate <Customer> p=(obj)-> obj.getCreditScore()>=700;
	System.out.println("Eligible Customer:");
	for(Customer c: customer) {
		if(p.test(c)==true) System.out.println(c);
	}
}
}

class Customer{
	private String name;
	private int creditScore;
	
	Customer(String name,int creditScore){
		this.name=name;
		this.creditScore=creditScore;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setCreditScore(int creditScore) {
		this.creditScore=creditScore;
	}
	public int getCreditScore() {
		return creditScore;
	}
	
	@Override
	public String toString() {
		return "Name:"+name;
	}
}
