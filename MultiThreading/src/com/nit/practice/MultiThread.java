package com.nit.practice;

public class MultiThread extends Thread {
	 public void run() {
	 System.out.println(Thread.currentThread
	().getId());
	 }
	 public static void main(String[] args) {
	 MultiThread nit = new MultiThread();
	 for(int i=0;i<10;i++) {
	 nit.start();
	 }
	 }
	}