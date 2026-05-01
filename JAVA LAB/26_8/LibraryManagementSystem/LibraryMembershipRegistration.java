/*
Q1. Library Membership Registration
Scenario:
You are building a registration form for a college library. A new student must
provide their details to register.

Requirements:

Variables:
fullName (String) -> student’s full name.
rollNumber (int) -> student’s roll number.
department (String) -> department name.
email (String) -> email address.
mobileNumber (long) -> student’s mobile number.

Methods:
setInput() -> pass values to the method in the parameters and assign the value passed to parameters into the instance variables using this 'keyword'.
displayDetails() -> prints the entered details in a formatted manner.

Expected Output Example:

Full Name: Arjun Kumar
Roll Number: 102
Department: Computer Science
Email: arjun.kumar@gmail.com
Mobile: 9876543210

*/
import java.util.Scanner;
class LibraryMembershipRegistration{
   String fullName;
   int rollNumber;
   String department;
   String email;
   long mobileNumber;
   
   public void setInput(String fullName,int rollNumber,String department,String email,long mobileNumber){
	   this.fullName=fullName;
	   this.rollNumber=rollNumber;
	   this.department=department;
	   this.email=email;
	   this.mobileNumber=mobileNumber;
   }
   
   public void display(){
	   System.out.println("Full name: "+this.fullName);
	   System.out.println("Roll Number: "+this.rollNumber);
	   System.out.println("Department: "+this.department);
	   System.out.println("Email: "+this.email);
	   System.out.println("Mobile: "+this.mobileNumber);
	   
	   
   }
   
}
