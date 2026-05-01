package com.nit.functionalInterface.lab;
import java.util.function.Consumer;
public class MainClass2 {
public static void main(String[] args) {
	Bill []bill= {  new Bill(301, "Ethan", 5000, 10),new Bill(302, "Sophie", 3000, 5)};
	
	Consumer <Bill> applyDiscount=(b)->{
	                                    double discountApplied=0;
	                                    discountApplied=(b.discount/100.0)*b.amount;
	                                    b.amount-=discountApplied;
	};
	
	Consumer <Bill> printSummary=(b)-> System.out.println("Discount applied for "+b.name+" : "+b.discount+"\nFinal Bill For "+b.name+" : "+b.amount);
	
	for(Bill b : bill) {
		applyDiscount.accept(b);
		printSummary.accept(b);
	}
}
}

class Bill{
	int id;
	String name;
	double amount;
	double discount;
	
	Bill(int id,String name,double amount,double discount){
		this.id=id;
		this.name=name;
		this.amount=amount;
		this.discount=discount;
	}
	
}
