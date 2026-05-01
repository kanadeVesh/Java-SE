package com.nit.usingThreadClass;

class Counter{
	
	static int i=10;
	
	public synchronized void increment() {
		i++;
		System.out.println(i+" Increment 1");
	}
	
	public synchronized void increment1() {
		i++;
		System.out.println(i+" increment 2");
	}
}

public class Synctest {
    public static void main(String[] args) {
		Counter c1=new Counter();
		Counter c2=new Counter();
		
		Thread t1=new Thread(()->c1.increment());
		Thread t2=new Thread(()->c2.increment1());
		
		t1.start();
		t2.start();
	}
}
