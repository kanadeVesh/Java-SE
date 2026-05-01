package com.nit.usingThreadClass;

public class PrintNum {
   public static void main(String[] args) {
	Printer printer=new Printer();
	
	Thread t1=new Thread(()->{
		try {
			printer.printNumbers(1);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	});
	Thread t2=new Thread(()->{
		try {
			printer.printNumbers(2);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	});
	Thread t3=new Thread(()->{
		try {
			printer.printNumbers(3);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	});
	
	t1.start();
	t2.start();
	t3.start();
}
}

class Printer{
	int num=1;
	int turns=1;
	
	public synchronized void printNumbers(int threadNo) throws InterruptedException{
		
		while(num<=10) {
			while(turns!=threadNo && num<=10) {
				wait();
			}
			
			if(num<=10) {
				System.out.println(threadNo+" Printed: "+num);
				turns=(turns%3)+1;
				num++;
				notifyAll();
			}
		}
	}
		
		
		
	}

