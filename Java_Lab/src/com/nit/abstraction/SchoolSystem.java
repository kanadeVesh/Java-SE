package com.nit.abstraction;

public class SchoolSystem {
     public static void main(String[] args) {
		Person[] person= {new Teacher("Varun",30),new Student("Baskar",21),new Principal("Mr.Naresh",50)};
		
		for(Person p: person) {
			p.displayDetails();
			p.getRole();
			p.PerformDuties();
			System.out.println("---------------------------------");
		}
	}
}

abstract class Person{
	String name;
	int age;

	Person(String name,int age){
		this.name=name;
		this.age=age;
	}
	
	public abstract void getRole();
	public abstract void PerformDuties();
	
	public void displayDetails() {
		System.out.println("Name:"+name+"\nAge:"+age);
	}
}

class Teacher extends Person{
	
	Teacher(String name,int age){
		super(name,age);
	}
	@Override
	public void getRole() {
		System.out.println("Role: Teacher");
	}
	
	@Override
	public void PerformDuties() {
		System.out.println("Teaching students and preparing lessons");
	}
}
class Student extends Person{
	Student(String name,int age){
		super(name,age);
	}
	@Override
	public void getRole() {
		System.out.println("Role: Student");
	}
	
	@Override
	public void PerformDuties() {
		System.out.println("Attending classes and completing assignments");
	}
}
class Principal extends Person{
	Principal(String name,int age){
		super(name,age);
	}
	@Override
	public void getRole() {
		System.out.println("Role: Principal");
	}
	
	@Override
	public void PerformDuties() {
		System.out.println("Managing school operations and supervising staff");
	}
}
