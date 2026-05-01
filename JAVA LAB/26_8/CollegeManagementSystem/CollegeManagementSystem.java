import java.util.Scanner;
class CollegeManagementSystem{
  public static void main(String []args){
	ResultGenerator rg=new ResultGenerator();
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Student Name:");
	String studentname=sc.nextLine();
	   System.out.println("Enter marks in Physics");
	   int physics=sc.nextInt();
	   System.out.println("Enter marks in Chemistry");
       int chemistry=sc.nextInt();
	   System.out.println("Enter Marks in Maths");
       int maths=sc.nextInt();
	   rg.calculateResult(studentname,physics,chemistry,maths);
	   rg.displayResult();
  }
}