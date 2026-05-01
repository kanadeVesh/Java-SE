package com.nit.usingThreadClass;

public class Bank {
private static volatile Bank test=null;

private Bank() {};

public static Bank getinstance() {
	if(test==null) {
		synchronized (Bank.class) {
			if(test==null) {
				test=new Bank();
			}
		}
	}
	return test;
}
}
