package com.nit.executorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Printer{
	
	volatile static int num=1;
	static int n=10;
	
	public synchronized void even() {
		
		while(num<=n) {
			if(num%2==0) {
				System.out.println("Even: "+num);
				num++;
				notify();
			}else {
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
	}
	
public synchronized void odd() {
		
		while(num<=n) {
			if(num%2!=0) {
				System.out.println("Odd: "+num);
				num++;
				notify();
			}else {
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
	}
}

public class PrintEvenOdd {
public static void main(String[] args) {
	Printer p=new Printer();
	ExecutorService service=Executors.newFixedThreadPool(2);
	service.submit(()->p.even());
	service.submit(()->p.odd());
	service.shutdown();
}
}
