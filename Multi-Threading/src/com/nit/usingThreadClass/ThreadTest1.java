package com.nit.usingThreadClass;

public class ThreadTest1 {

	public static void main(String[] args) {
		
		Thread t1=new Thread(()->{
			for(int i=0;i<=10;i++) {
				System.out.println(i+" "+Thread.currentThread().getName());
			}
		});
		
		Thread t2=new Thread(()->{
			for(int i=0;i<=10;i++) {
				System.out.println(i+" "+Thread.currentThread().getName());
			}
		});
		
		t1.start();
		t2.start();

	}

}
