package com.nit.usingThreadClass;

public class SingletonThreadTest {
public static void main(String[] args) {
	Thread t1=new Thread(()->{
		Bank b=Bank.getinstance();
		System.out.println(b.hashCode());
	});
	Thread t2=new Thread(()->{
		Bank b=Bank.getinstance();
		System.out.println(b.hashCode());
	});
	
	t1.start();
	t2.start();
}
}
