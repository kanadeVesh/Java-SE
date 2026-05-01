package com.nit.functionalInterface.lab;
import java.util.function.Consumer;
public class MainClass1 {
  public static void main(String[] args) {
	  Employee emp[]= {new Employee("Jake", "IT"), new Employee("Nina", "HR")};
	Consumer<Employee> c=(e)-> System.out.println("Hello "+e.name+" From "+e.dept+" department");
	
	for(Employee e: emp) {
		c.accept(e);
	}
}
}

class Employee{
	String name;
	String dept;
	
	Employee(String name,String dept){
		this.name=name;
		this.dept=dept;
	}
	
}