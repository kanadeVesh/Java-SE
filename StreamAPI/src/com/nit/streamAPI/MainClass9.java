package com.nit.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//wap to create a list emp objects .each emp will have names designation,sal,year of experince
//filter and display the employees whoes sal is more than 5000
public class MainClass9 {
public static void main(String[] args) {
	List<Employee> emp=Arrays.asList(
			new Employee("Raju","JSD",30000,1),
			new Employee("Vedant","SDE",2000,2),
			new Employee("Yash","CEO",30000,0)
			);
	
	List<Employee> sremp=emp.stream().filter(e->e.salary>5000).collect(Collectors.toList());
	System.out.println("Employees with salary more than 5k :");
	sremp.forEach(System.out::println);
	
}
}

class Employee{
	String name;
	String designation;
	double salary;
	int yoe;
	public Employee(String name, String designation, double salary, int yoe) {
		super();
		this.name = name;
		this.designation = designation;
		this.salary = salary;
		this.yoe = yoe;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", designation=" + designation + ", salary=" + salary + ", yoe=" + yoe + "]";
	}
	
	
	
	
}
