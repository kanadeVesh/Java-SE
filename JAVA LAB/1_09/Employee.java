import java.util.Scanner;
class Employee{
    static Scanner sc=new Scanner(System.in);
    double percent;
    double salary;
    String employeeName;
    static int count;
    int empId;
    double Salaryraise;

    public void raiseSalary(){
        this.count++;
        this.empId=this.count;
         System.out.println("Enter Name of Employee "+empId+":");
        this.employeeName=sc.nextLine();
        System.out.println("Enter Salary of Employee "+empId+":");
        this.salary=sc.nextDouble();
        System.out.println("Enter salary raise percentage for Employee "+empId+":");
        this.percent=sc.nextDouble();

        this.Salaryraise=(this.salary/100.0)*this.percent+this.salary;
    }

    public void display(){
        System.out.println("Updated Employee Details:");
        System.out.println("Employee Name:"+this.employeeName);
        System.out.println("Salary:"+Salaryraise);
    }

    public static void main(String[] args){
        Employee e1=new Employee();
        Employee e2=new Employee();
        e1.raiseSalary();
        e1.display();
		sc.nextLine();
        e2.raiseSalary();
        e2.display();
    }
}