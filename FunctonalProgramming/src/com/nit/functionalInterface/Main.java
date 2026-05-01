package com.nit.functionalInterface;
import java.util.function.Consumer;
public class Main{
	public static void main(String[] args) {
		Employee e1=new Employee("Shreyash",1000,"SDE");
		Employee e2=new Employee("Vesh",2000,"manager");
		Employee e3=new Employee("Yash",3000,"Clerk");
		Employee[] employee= {e1,e2,e3};
		
		Consumer<Employee> c=(obj)->{obj.salary+=5000; System.out.println(obj);};
		
		for(Employee e: employee) {
			c.accept(e);
		}
	}
}

class Employee {
    String name;
    double salary;
    String designation;
    
    Employee(String name,double salary,String designation){
    	this.name=name;
    	this.salary=salary;
    	this.designation=designation;
    }
    
    
    @Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + ", designation=" + designation + "]";
	}

}

