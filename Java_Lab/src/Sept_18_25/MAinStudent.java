package Sept_18_25;
import java.util.Scanner;
public class MAinStudent {
     public static void main(String[] args) {
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("enter student name:");
    	 String name=sc.nextLine();
    	 System.out.println("enter roll No");
    	 int rollNo=sc.nextInt();
    	 sc.nextLine();
    	 System.out.println("Enter course Name:");
    	 String course=sc.nextLine();
    	 Student s=new Student(name,rollNo,course);
    	 System.out.println(s.displayDetails());
     }
}
