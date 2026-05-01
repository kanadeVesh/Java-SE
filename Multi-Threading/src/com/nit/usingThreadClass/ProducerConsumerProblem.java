package com.nit.usingThreadClass;

public class ProducerConsumerProblem {

	public static void main(String[] args) {
		Factory f=new Factory();
		
		Thread producer=new Thread(()->{
			for(int i=1;i<=5;i++) {
				try {
					Thread.sleep(3000);
					f.produce(i);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});
		Thread consumer=new Thread(
				()->{
					for(int i=1;i<=5;i++) {
						try {
							
							f.consume();
							Thread.sleep(3000);
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				}
				);
		
		producer.start();
		consumer.start();
	}
}

class Factory{
	
	int sharedBuffer=0;
	boolean flag=false;
	
	public synchronized void produce(int value) throws InterruptedException {
		while(flag) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		sharedBuffer=value;
		flag=true;
		System.out.println("Produced: "+sharedBuffer);
		
		notify();
	}
	
	public synchronized void consume() throws InterruptedException {
		while(!flag) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		flag=false;
		notify();
		System.out.println("Consumed: "+sharedBuffer);
		
	}
}
