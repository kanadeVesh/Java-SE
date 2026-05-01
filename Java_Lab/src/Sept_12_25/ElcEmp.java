package Sept_12_25;
import java.util.Scanner;
public class ElcEmp {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Employee e=new Employee();
		System.out.println("Enter First Name:");
		String firstName=sc.nextLine();
		e.setFirstName(firstName);
		System.out.println("Enter Last name:");
		String lastName=sc.nextLine();
		e.setLastName(lastName);
		System.out.println("Enter Emp ID");
		int employeeId=sc.nextInt();
		e.setEmployeeId(employeeId);
		System.out.println("Enter salary:");
		double salary=sc.nextDouble();
		e.setSalary(salary);
		System.out.println("Enter NoOfProject:");
		int noOfProject=sc.nextInt();
		e.setNoOfProject(noOfProject);
		
		System.out.println(e.getFirstName()+" Salary before updation:"+e.getSalary());
		e.calculateSalary();
		System.out.println(e.getFirstName()+" Salary after Updation:"+e.getSalary());
	}
}
