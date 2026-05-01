package com.nit.usingThreadClass;

public class DaemonTest{
public static void main(String[] args) {
	Test1 daemon=new Test1();
	Test2 user=new Test2();
	
	daemon.setDaemon(true);
	user.start();
	daemon.start();
}
	
}

class Test1 extends Thread{
	@Override
	public void run() {
		for(int i=0;i<100;i++) {
			System.out.println("Daemon Thread is running.........");
		}
		System.out.println("Daemon Thread terminated");
	}
}
class Test2 extends Thread{
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("User Thread is running.........");
		}
		System.out.println("User Thread Execution is finished");
	}
}
