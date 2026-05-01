 import java.util.Scanner;
class LibraryManagementSystem{
 public static void main(String []args){
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter Full Name: ");
       String fullName=sc.nextLine();
       System.out.println("Enter Roll Number: ");
       int rollNumber=sc.nextInt();
	   sc.nextLine();
       System.out.println("Enter Department name: ");
       String department=sc.nextLine();
       System.out.println("Enter your email: ");
       String email=sc.nextLine();
       System.out.println("Enter Mobile No: ");
       long mobileNumber=sc.nextLong();
	    LibraryMembershipRegistration lmr=new LibraryMembershipRegistration();
		 lmr.setInput(fullName,rollNumber,department,email,mobileNumber);
		 lmr.display();
   }
   }