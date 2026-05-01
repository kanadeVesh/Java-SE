import java.util.Scanner;
class Udemy{
  public static void main(String []args){
    CourseFeedback cf=new CourseFeedback();
	Scanner sc=new Scanner(System.in);
	   System.out.println("Enter Your name:");
	   String studentName=sc.nextLine();
	    System.out.println("Enter Your Course name:");
       String courseName=sc.nextLine();
	    System.out.println("Rate Us out of 5");
       float rating=sc.nextFloat();
	   sc.nextLine();
	   System.out.println("Give your feedback");
	   String feedback=sc.nextLine();
	   
	   
	   cf.collectFeedback(studentName,courseName,rating,feedback);
	   cf.displayFeedback();
  }
}