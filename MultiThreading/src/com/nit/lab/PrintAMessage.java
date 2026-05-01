package com.nit.lab;

public class PrintAMessage {
public static void main(String[] args) {
	Print print=new Print("hello java Thread");
	print.start();
}
}

class Print extends Thread{
	String str;
	Print(String str){
		this.str=str;
	}
	@Override
	public void run() {
		System.out.println(str.toUpperCase());
	}
}
