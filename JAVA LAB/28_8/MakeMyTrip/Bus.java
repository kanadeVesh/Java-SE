/*
2. RedBus (Bus Ticket Booking App)
Scenario: RedBus wants to track tickets booked per bus and overall. 
Each bus can only remember the last passenger name who booked (no arrays).

Create a class Bus with:
An instance variable busNumber.
An instance variable lastPassengerName.
An instance variable seatsAvailable.
A static variable totalTicketsBooked.
A method bookTicket(String passengerName) which decreases seatsAvailable and increases
totalTicketsBooked.
Question: Show how booking from multiple buses affects totalTicketsBooked.

*/

class Bus{
	int busNumber;
	String lastPassengerName;
	int seatAvailable;
	static int totalTicketsBooked;
	
	  public void setBusDetails(int busNumber,int seatAvailable){
		  this.busNumber=busNumber;
		  this.seatAvailable=seatAvailable;
	  }
	  
	  public void bookTicket(String passengerName){
		  if(this.seatAvailable>0){
			  this.lastPassengerName=passengerName;
			  this.seatAvailable--;
			  totalTicketsBooked++;
		  }else{
			  System.out.println("Bus is full try again next time");
		  }
		  System.out.println("LastPassengerName:"+lastPassengerName);
		   System.out.println("seatAvailable:"+seatAvailable);
		    System.out.println("totalTicketsBooked"+totalTicketsBooked);
		  
	  }
	  
	  public static void main(String[] args){
		  BusTicketBookingSystem bt=new BusTicketBookingSystem();
		  BusTicketBookingSystem bt1=new BusTicketBookingSystem();
		  
         bt.setBusDetails(101,40);
		 bt.bookTicket("Shreyash");
		 bt1.setBusDetails(102,30);
		 bt1.bookTicket("vedant");
	  }
}