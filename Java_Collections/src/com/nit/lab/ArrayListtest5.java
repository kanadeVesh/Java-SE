package com.nit.lab;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListtest5 {
public static void main(String[] args) {
	StudentgradeManagement s1=new StudentgradeManagement();
	s1.addgrades(85);
	s1.addgrades(76);
	s1.addgrades(93);
	s1.addgrades(55);
	System.out.println("avg ="+s1.calculateAvg());
	s1.findHighest();
}
}

class StudentgradeManagement{
	private ArrayList<Integer> grades=new ArrayList<Integer>();
	
	public void addgrades(int marks) {
		grades.add(marks);
	}
	
	public double calculateAvg() {
		double total=0;
		for(int i=0;i<grades.size();i++) {
			total+=grades.get(i);
		}
		return total/grades.size();
	}
	
	public void findHighest() {
//		int highestmarks=0;
//		for(int i=0;i<grades.size();i++) {
//			if(grades.get(i)>grades.get(i+1-i)) {
//				highestmarks=grades.get(i);
//			}
//		}
		System.out.println("Highest grade is:"+Collections.max(grades));
	}
	
}

