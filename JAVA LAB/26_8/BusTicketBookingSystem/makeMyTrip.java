import java.util.Scanner;
class MakeMyTrip{
   public static void main(String []args){
	   BusTicketBookingSystem btbs=new BusTicketBookingSystem();
   Scanner sc=new Scanner(System.in);
   
   System.out.println("Enter Passenger Name: ");
   String passengerName= sc.nextLine();
    System.out.println("Enter your Source City: ");
	String sourceCity= sc.nextLine();
	 System.out.println("Enter your Destination: ");
	String destinationCity= sc.nextLine();
	 System.out.println("Enter Number of tickets: ");
	int tickets=sc.nextInt();
	
	btbs.setInput(passengerName,sourceCity,destinationCity);
	btbs.calculateFare(tickets);
	btbs.displayBookingDetails();
   }
}