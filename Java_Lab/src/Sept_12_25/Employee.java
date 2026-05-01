package Sept_12_25;
public class Employee {
	private String firstName;
	private String LastName;
	private int employeeId;
	private double salary;
	private int noOfProject;
	
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setLastName(String lastName) {
		LastName = lastName;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public double getSalary() {
		return salary;
	}
    public void setNoOfProject(int noOfProject) {
    	if(noOfProject>0) {
    		this.noOfProject=noOfProject;
    	}else {
    		System.out.println("Invalid no of Project");
    		System.exit(0);
    	}
    	
    }
    
    public double calculateSalary() {
    	if(noOfProject>5 && noOfProject<=10) {
    		salary+=5000;
    	}else if(noOfProject>10 && noOfProject<=20) {
    		salary+=10000;
    	}else {
    		salary+=15000;
    	}
    	return salary;
    }

}
