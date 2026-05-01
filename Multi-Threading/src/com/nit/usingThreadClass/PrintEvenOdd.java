package com.nit.usingThreadClass;

public class PrintEvenOdd {
	int i=1;
	int limit=100;
	
	public synchronized void even() {
		while(i<=limit) {
			if(i%2==0) {
				System.out.println("Even No: "+i);
				i++;
				notify();
			}else {
				try {
					wait();
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
		}
		notify();
	}
	
	public synchronized void odd() {
		while(i<=limit) {
			if(i%2!=0) {
				System.out.println("Odd No: "+i);
				i++;
				notify();
			}else {
				try {
					wait();
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
		}
		notify();
	}
	
		public static void main(String[] args) {
			PrintEvenOdd p=new PrintEvenOdd();
			
			Thread even=new Thread(()->p.even());
			Thread odd=new Thread(()->p.odd());
			
			even.start();
			odd.start();

	}

}
