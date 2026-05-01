import java.util.Scanner;
class Employee{
	static  Scanner sc=new Scanner(System.in);
    static String companyname="TechCorp";
    double salary;

    public void assignSalary(){
        this.salary=sc.nextDouble();
    }

    public void displaySalary(){
        System.out.println("Company Name:"+companyname);
        System.out.println("Salary:"+this.salary);
    }
    public static void main(String []args){
         Employee E1=new Employee();
		  Employee E2=new Employee();
		   Employee E3=new Employee();
         E1.assignSalary();
		 E2.assignSalary();
		 E3.assignSalary();
         E1.displaySalary();
		  E2.displaySalary();
		   E3.displaySalary();
	}
}