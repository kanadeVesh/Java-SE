package com.nit.functionalInterface.lab;

import java.util.function.Predicate;

public class OnlineEdTech {
   public static void main(String[] args) {
	Student []student= {new Student("David", 6, 4.6),new Student("Eve", 4, 4.9),new Student("Frank", 7, 4.4)};
	
	Predicate <Student> p=(obj)-> obj.getCourseCompleted()>=5 && obj.getRating()>=4.5;
	
	System.out.println("Eligible mentors");
	for(Student s: student) {
		if(p.test(s)==true)System.out.println(s);
	}
}
}

class Student{
	private String name;
	private int courseCompleted;
	private double rating;
	
	Student(String name,int courseCompleted,double rating){
		this.name=name;
		this.courseCompleted=courseCompleted;
		this.rating=rating;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setCourseCompleted(int courseCompleted) {
		this.courseCompleted=courseCompleted;
	}
	public int getCourseCompleted() {
		return courseCompleted;
	}
	public void setRating(double rating) {
		this.rating=rating;
	}
	public double getRating() {
		return rating;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", courseCompleted=" + courseCompleted + ", rating=" + rating + "]";
	}
	
}
