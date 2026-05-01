/*
Q4. Bus Ticket Booking System
Scenario:
A bus ticket booking system calculates the total fare for passengers.

Requirements:
Variables:
passengerName (String) -> passenger’s name.
sourceCity (String) -> starting city.
destinationCity (String) -> destination city.
tickets (int) -> number of tickets booked.
pricePerTicket (float) -> cost of a single ticket.

Methods:
calculateFare() -> multiplies tickets × pricePerTicket.
displayBookingDetails() -> prints passenger info and total fare.

Expected Output Example:
Passenger: Ankit Verma
From: Delhi
To: Jaipur
Tickets: 3
Price per Ticket: Rs.450.0
Total Fare: Rs.1350.0

*/

class BusTicketBookingSystem{
    String passengerName;
	String sourceCity;
	String destinationCity;
	int tickets;
	static double pricePerTicket=450;
	double totalFare;
	
	public void setInput(String pname,String sCity,String dCity){
		this.passengerName=pname;
		this.sourceCity=sCity;
		this.destinationCity=dCity;
	}
	public void calculateFare(int tickets){
		this.tickets=tickets;
		this.totalFare=tickets*pricePerTicket;
	}
	
	public void displayBookingDetails(){
		System.out.println("-------------------------------------------Passenger Details-------------------------------------------");
		System.out.println("Passenger: "+passengerName);
		System.out.println("From: "+sourceCity);
		System.out.println("To: "+destinationCity);
		System.out.println("Tickets"+ tickets);
		System.out.println("Price Per Ticket:"+BusTicketBookingSystem.pricePerTicket);
		System.out.println("TotalFare: "+totalFare);
		System.out.println("-------------------------------------------------------------------------------------------------------");
	}
}