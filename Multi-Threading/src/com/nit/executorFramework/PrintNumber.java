package com.nit.executorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PrintNumber {
public static void main(String[] args) {
	Printer1 printer=new Printer1();
	
	ExecutorService service=Executors.newFixedThreadPool(3);
	service.submit(
			()->{
				try {
					printer.print(1);
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
			);
	service.submit(
			()->{
				try {
					printer.print(2);
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
			);
	service.submit(
			()->{
				try {
					printer.print(3);
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
			);
	service.shutdown();
}
}

class Printer1{
	int num=1;
	int turns=1;
	
	public synchronized void print(int threadNo) throws InterruptedException{

		while(num<=10) {
			while(turns!=threadNo && num<=10) {
				wait();
			}
			if(num<=10) {
				System.out.println("Thread No: "+threadNo+" Printed: "+num);
				turns=(turns%3)+1;
				num++;
				notifyAll();
			}
		}
	}
}
