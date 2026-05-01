package com.nit.lab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
public class ArrayListTest2 {
	public static void display(ArrayList<Integer> ticket) {
		System.out.println("Ticket ids..");
		for(Object e:ticket) {
			System.out.println(e+"\n");
		}
	}
	public static void display1(ArrayList<Integer> ticket) {
		Iterator<Integer> itr=ticket.iterator();
		System.out.println("Ticket ids..");
		while(itr.hasNext()) {
			Integer integer=itr.next();
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		System.out.println(integer);
		}
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	ArrayList<Integer> ticket=new ArrayList<Integer>();
	System.out.println("Enter ticket ids");
	
	for(int i=1;i<=5;i++) {
		int n=sc.nextInt();
		ticket.add(n);
	}
	
	display1(ticket);
	sc.close();
}
}


