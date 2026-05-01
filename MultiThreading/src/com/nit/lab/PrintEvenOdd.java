package com.nit.lab;
public class PrintEvenOdd{
public static void main(String[] args) {
	Even e=new Even();
	Odd o=new Odd();
	e.start();
	o.start();
	
	
}
}

class Even extends Thread{
	@Override
	public void run() {
		for(int i=1;i<=20;i++) {
			if(i%2==0) {
				System.out.println(i+" is Even Number");
			}
		}
	}
}

class Odd extends Thread{
	@Override
	public void run() {
		for(int i=1;i<=20;i++) {
			if(i%2!=0) {
				System.out.println(i+" is odd Number");
			}
    	}
    }
}
