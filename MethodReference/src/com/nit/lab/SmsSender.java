package com.nit.lab;
import java.util.function.Consumer;
public class SmsSender {
	public void sendSms(long mn) {
		if(mn>0) {
			System.out.println("SMS send to: "+mn);
		}else {
			System.out.println("Invalid number");
		}
	}
	
	public static void main(String[] args) {
		SmsSender s1=new SmsSender();
		long mn=9876543210l;
		
		Consumer<Long> c=s1::sendSms;
		c.accept(mn);

	}
}
