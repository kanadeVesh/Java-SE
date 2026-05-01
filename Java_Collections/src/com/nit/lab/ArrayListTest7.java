package com.nit.lab;
import java.util.ArrayList;
//import java.util.Scanner;
public class ArrayListTest7 {
public static void main(String[] args) {
	ArrayList<String> movieList=new ArrayList<String>();
	//Scanner sc=new Scanner(System.in);
	System.out.println("Enter how many elements you want to put in your list:");
//	int e=sc.nextInt();
//	for(int i=0;i<e;i++) {
//		movieList.add(sc.next());
//	}
movieList.add("ironMan1");
movieList.add("ironMan2");
movieList.add("ironMan3");


	movieList.forEach(System.out::println);
	System.out.println();
	
	movieList.remove("ironMan5");
	System.out.println("updated list after removing:");
	movieList.forEach(System.out::println);
//	sc.close();

}
}
