package Inheritance;
//write a program to demonstrate use of single level inheritance in the following application.
//In a software company every employee has basic details such as:
//Name, empId and salary. A manager is also an employee but has additional responsibilities,
   //such as managing a department and approving leaves of the team members.
//
//Write a java program to implement this scenario using single level inheritance where:
//-the employee class stores general employees details and method.
//-The manager class inherits from the employee class and adds extra functionality specific to manager
//
//Employee:
//   -name,employeeId,salary
//   -Parametrized constructor to initialize the data members
//   -displayDetails() to display employee information
//   -work() to print "Employee working on assigned task"
//
//Manager:
//- Department
//-parameterized constructor to initialize all fields(Use super call)
//-approve leaves(String employee Name)
//-display Manager details to display details of the manager;
public class Employee {
	String name;
	int employeeId;
	double salary;
	public Employee(String name, int employeeId, double salary) {
		this.name = name;
		this.employeeId = employeeId;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", employeeId=" + employeeId + ", salary=" + salary + "]";
	}
	
	public void work() {
		System.out.println();
	}
	
}
class Manager extends Employee{
	 String department;
	 public Manager(String name, int employeeId, double salary,String department) {
		super(name, employeeId, salary);
		this.department=department;
		
	 }
	 public void approveLeaves(String employeeName) {
		 
	 }
	 @Override
	 public String toString() {
		return "Manager [department=" + department + ", name=" + name + ", employeeId=" + employeeId + ", salary="
				+ salary + "]";
	 }
	 
 }
class User{
	public static void main(String[] args) {
		Employee employee=new Employee("Shreyash",101,12345);
		
	}
}
