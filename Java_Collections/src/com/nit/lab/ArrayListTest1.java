package com.nit.lab;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListTest1 {
	
	public static void display(ArrayList<Student> attendance) {
		for(Student s:attendance) {
			System.out.println(s+"\n");
		}
	}
	public static void display2(ArrayList<Student> attendance) {
		Iterator<Student> itr=attendance.iterator();
		while(itr.hasNext()) {
			Student s=itr.next();
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(s);
			
		}
	}
	
public static void main(String[] args) {
	ArrayList<Student> attendence=new ArrayList<Student>();
	attendence.add(new Student("Shreyash"));
	attendence.add(new Student("Yash"));
	attendence.add(new Student("vedant"));
	attendence.add(new Student("Vesh"));
	attendence.add(new Student("Jayesh"));
	
	display2(attendence);
}
}

class Student{
	String name;
	
	Student(String name){
		this.name=name;
	}
	
	@Override
	public String toString() {
		return "Name= "+name;
	}
	
}
