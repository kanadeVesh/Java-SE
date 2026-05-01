package com.nit.lab;
import java.util.function.BiFunction;

public class FinTechStartUp {
 public static void main(String[] args) {
	PaymentGateway p1=new CreditCard("Vedant",1000);
	 PaymentGateway p2=new DebitCard("Yash",2000);
	ProcessPayment payment=PaymentGateway::makePayment;
	payment.process(p1, 1000);
	
}
}

@FunctionalInterface
interface ProcessPayment{
	void process(PaymentGateway pg,double amount);
}

interface PaymentGateway {
	public void makePayment(double amount);
}

class CreditCard implements PaymentGateway{
	String cardHolderName;
	double balance;
	public CreditCard(String cardHolderName, double balance) {
		this.cardHolderName = cardHolderName;
		this.balance = balance;
	}
	
	@Override
	public void makePayment(double amount) {
		if(balance>=amount) {
			balance-=amount;
			System.out.println("payment successfull");
			
		}else {
         System.out.println("Insufficient balance ");
		}
	}

	@Override
	public String toString() {
		return "CreditCard [cardHolderName=" + cardHolderName + ", balance=" + balance + "]";
	}
	
}
class DebitCard implements PaymentGateway{
		String cardHolderName;
		double balance;
		public DebitCard(String cardHolderName, double balance) {
			this.cardHolderName = cardHolderName;
			this.balance = balance;
		}
		
		@Override
		public void makePayment(double amount) {
			if(balance>=amount) {
				balance-=amount;
				System.out.println("payment successfull");
				
			}else {
	         System.out.println("Insufficient balance ");
			}
		}
		

		@Override
		public String toString() {
			return "DebitCard [cardHolderName=" + cardHolderName + ", balance=" + balance + "]";
		}
		
		
}
