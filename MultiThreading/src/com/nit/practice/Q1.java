package com.nit.practice;
//write a program to create 2 different custom threads, pass value of number of iterations done by the user
//create parameterize constructor to receive the number of iterations.Override run method to execute a loop for n number of iterations based on users input
//hint:take an instance variable to initialize the n of iterations
public class Q1 {
public static void main(String[] args) {
	MyThread m=new MyThread(10);
	MyThread2 m2=new MyThread2(10);
	
	Thread th=new Thread(()->m.m1());
	Thread t1=new Thread(()->m2.m2());
	
	th.start();
	t1.start();
	
	
}
}

class MyThread extends Thread{
	int n;
	MyThread(int n){
		this.n=n;
	}
	
	public void m1() {
		for(int i=0;i<=n;i++) {
			System.out.println("T1--->"+i);
		}
	}
}
class MyThread2 extends Thread{
	int n;
	MyThread2(int n){
		this.n=n;
	}
	
	public void m2() {
		for(int i=0;i<=n;i++) {
			System.out.println("T2:----> "+i);
		}
	}
}
