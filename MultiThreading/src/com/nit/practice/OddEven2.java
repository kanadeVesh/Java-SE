package com.nit.practice;

public class OddEven2 {
public static void main(String[] args) {
	PrintNumbers p=new PrintNumbers();
	Thread t1=new Thread(()->p.printEven());
	Thread t2=new Thread(()->p.printOdd());
	t1.start();
	t2.start();
}
}

class PrintNumbers{
	boolean isOddTurn=false;
	public synchronized void printEven() {
		while(isOddTurn) {
			try {
				System.out.println("even is waiting");
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		for(int i=0;i<=10;i++) {
			if(i%2==0) {
				System.out.println("even: "+i);
			}
		}
		isOddTurn=true;
		notify();
	}
	public synchronized void printOdd() {
		while(!isOddTurn) {
			try {
				System.out.println("Odd is waiting");
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		for(int i=0;i<=10;i++) {
			if(i%2!=0) {
				System.out.println("ODD: "+i);
			}
		}
		
		
	}
}
