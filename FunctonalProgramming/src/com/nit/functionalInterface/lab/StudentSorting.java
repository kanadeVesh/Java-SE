package com.nit.functionalInterface.lab;

import java.util.Arrays;
import java.util.Comparator;

public class StudentSorting {
	
	public static void print(Student1[] s1) {
		for(Student1 student: s1) {
	    	System.out.println(student);
	    }
	}
public static void main(String[] args) {
	Student1 s1  = new Student1(10,"Amit", 57);
    Student1 s2  = new Student1(9,"Rahul", 13);
    Student1 s3  = new Student1(8,"Sneha", 92);
    Student1 s4  = new Student1(7,"Priya", 44);
    Student1 s5  = new Student1(6,"Karan", 18);
    Student1 s6  = new Student1(5,"Neha", 73);
    Student1 s7  = new Student1(4,"Rohan", 5);
    Student1 s8  = new Student1(3,"Sita", 81);
    Student1 s9  = new Student1(2,"Vikas", 29);
    Student1 s10 = new Student1(1,"Ria", 64);
    
    Student1 s[]= {s1,s2,s3,s4,s5,s6,s7,s8,s9,s10};
    Arrays.sort(s);
    print(s);
    System.out.println("Sorted by name:\n");
    //comparator sorted by name
    Comparator<Student1> sortByName=(stu1,stu2)-> stu1.name.compareTo(stu2.name);
    Arrays.sort(s,sortByName);
    print(s);
    
    //comparator sort by marks
    System.out.println("Sorted by Marks:\n");
    Comparator<Student1> sortByMarks=(stu1,stu2)->-Integer.compare(stu1.marks, stu2.marks);
    Arrays.sort(s,sortByMarks);
    print(s);
}
}

 class Student1 implements Comparable<Student1>{
	
	 int id;
	 String name;
	 int marks;
	 
	 Student1(int id,String name,int marks){
		 this.id=id;
		 this.name=name;
		 this.marks=marks;
	 }
	 
	 @Override
	 public int compareTo(Student1 s1) {
		// TODO Auto-generated method stub
		 return Integer.compare(this.id, s1.id);
	 }

	 @Override
	 public String toString() {
		return "Student1 [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	 }
	 
}
