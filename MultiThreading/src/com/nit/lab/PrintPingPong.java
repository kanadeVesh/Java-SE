package com.nit.lab;

public class PrintPingPong {
public static void main(String[] args) {
	Ping p=new Ping();
	Pong p1=new Pong();
	
	p.start();
	p1.start();
}
}

class Ping extends Thread{
	@Override
	public void run() {
for(int i=0;i<=5;i++) {
	System.out.println("PING");
	try {
		Thread.sleep(500);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		}
	}
}

class Pong extends Thread{
	@Override
	public void run() {
for(int i=0;i<=5;i++) {
	System.out.println("PONG");
	try {
		Thread.sleep(500);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		}
		
	}
}
