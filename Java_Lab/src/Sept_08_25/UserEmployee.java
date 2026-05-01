package Sept_08_25;
import java.util.Scanner;
public class UserEmployee {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		EmployeeSalaryCalculator e1=new EmployeeSalaryCalculator();
		
		System.out.println("Enter Basic Salary: ");
		double basicSalary=sc.nextDouble();
		System.out.println("Enter Hra:");
		double hra=sc.nextDouble();
		System.out.println("Enter da:");
		double da=sc.nextDouble();
		System.out.println("Enter Tax:");
		double tax=sc.nextDouble();
		
		e1.setBasicSalary(basicSalary);
		e1.setHra(hra);
		e1.setDa(da);
		e1.setTaxPercentage(tax);
		
		System.out.println("Basic salary: "+e1.getBasicSalary()+"\nHra: "+e1.getHra()+"\nda: "+e1.getDa()+"\ntax: "+e1.getTaxPercentage());
	    System.out.println("GrossSalary:"+e1.calculateGrossSalary());
	    System.out.println("NetSalary:"+e1.calculateNetSalary());
	    sc.close();
    }
}

