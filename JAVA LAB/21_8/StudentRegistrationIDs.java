/*
2. Student Registration IDs
Imagine a program where each new student gets a unique registration number automatically starting from 1000.
If you use a local variable, what problem will you face when generating IDs?
How can you use a static variable to ensure every student gets a unique ID without restarting from 1000 each time?
*/
import java.util.Scanner;
class StudentRegistrationIDs{
        public static int id=1000;
		public static void assignID(){
			id++;
			System.out.println("Your Registration ID is: "+id);
			
		}
		
		public static void main(String[] args){
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the number of students you want to assign ID's");
			int input=sc.nextInt();
			for(int i=1;i<=input;i++){
				assignID();
			}
		}
}