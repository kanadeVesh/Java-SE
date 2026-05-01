package com.nit.lab;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayList3 {
public static void main(String[] args) {
	
	ArrayList<Employee> e=new ArrayList<Employee>();
	e.add(new Employee("vesh",10,20000));
	e.add(new Employee("Yash",9,10000));
	e.add(new Employee("Shreyash",8,80000));
	e.add(new Employee("Vedant",7,9000000));
	e.add(new Employee("Mukesh",6,2000));
	
	Collections.sort(e,(emp1,emp2)->Double.compare(emp2.sal,emp1.sal));
	e.forEach(System.out::println);
	
}
}

class Employee {
	String name;
	int id;
	double sal;
	public Employee(String name, int id, double sal) {
		super();
		this.name = name;
		this.id = id;
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", sal=" + sal + "]";
	}
}
