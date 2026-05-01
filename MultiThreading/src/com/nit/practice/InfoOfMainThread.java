package com.nit.practice;

public class InfoOfMainThread {
	
public static void main(String[] args) {
	Thread th=Thread.currentThread();
	System.out.println("Name of Thread:"+th.getName());
	System.out.println("State of thread:"+th.getState());
	System.out.println("ID of thread:"+th.getId());
	System.out.println("Thread Group:"+th.getThreadGroup());
}
}
