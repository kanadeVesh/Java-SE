package com.nit.practice;

public class Synchronizationeg {
	public static void main(String[] args) {
		Bank b=new Bank(100);
		Thread t1=new Thread(()->b.deposit(500),"Anuj");
		Thread t2=new Thread(()-> b.deposit(1000),"Raju");
		t1.start();
		t2.start();
	}
}

class Bank{
	private int balance;
	Bank(int balance){
		this.balance=balance;
	}
	
	public synchronized void deposit(int amount) {
		System.out.println("Thread depositing the amount:"+Thread.currentThread().getName());
		balance+=amount;
		System.out.println("Balance Updated.New Balance="+balance);
	}
}
