package Sept_18_25;

public class Employee {
private String employeeName;
private int empId;
private double salary;

Employee(String employeeName,int empId,double salary){
	if(employeeName.isEmpty() || empId<0 || salary<0) {
		System.out.println("Invalid Input");
		System.exit(0);
	}else {
		this.employeeName=employeeName;
		this.empId=empId;
		this.salary=salary;
	}
	
}
public String display() {
	return "empName:"+employeeName+
			"\nempId:"+empId+
			"\nSalary:"+salary;
}
}
