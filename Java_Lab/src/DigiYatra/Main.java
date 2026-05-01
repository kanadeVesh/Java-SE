package DigiYatra;
import java.util.Scanner;
public class Main {
	public static void main(String[] args){
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter Passenger name:");
	    String fullName=sc.nextLine();
	    String passengerId=sc.nextLine();
	    String passportNumber=sc.nextLine();
	    String flightNumber=sc.nextLine();
	    Passenger_Verification_System p1=new Passenger_Verification_System(fullName,passengerId,passportNumber,flightNumber);
	    p1.verifyIdentity();
	    p1.verifyIdentity(passportNumber);
	    }
}
