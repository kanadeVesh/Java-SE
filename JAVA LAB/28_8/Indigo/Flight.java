/*
3. Indigo (Airline Booking System)
Scenario: Indigo tracks seat bookings for flights but can only remember the 
last passenger booked.

Create a class Flight with:
An instance variable flightNumber.
An instance variable lastPassengerName.
An instance variable seatsAvailable.
A static variable totalFlightsBooked.
A method bookSeat(String passengerName) that updates lastPassengerName and increments
the static counter.
Question: Demonstrate booking seats on multiple flights and show how 
totalFlightsBooked changes.

*/

class Flight{
	String lastPassengerName;
	int flightNumber;
	int seatAvailable;
	static int totalFlightBooked;
	
	public void setFlightDetail(int flightNumber,int seatAvailable){
		this.flightNumber=flightNumber;
		this.seatAvailable=seatAvailable;	
	}
     public void bookSeat(String passengerName){
	if(this.seatAvailable>0){
		this.lastPassengerName=passengerName;
		seatAvailable--;
		totalFlightBooked++;
	}else{
		System.out.println("Flight is full");
	}
	
	System.out.println("Lastpassengername:"+this.lastPassengerName);
	System.out.println("Flight Number:"+this.flightNumber);
	System.out.println("SeatAvailable:"+this.seatAvailable);
	System.out.println("TotalFlightBooked:"+totalFlightBooked);
}

public static void main(String[] args){
	Flight f=new Flight();
	Flight f1=new Flight();
	
	f.setFlightDetail(101,50);
	f.bookSeat("Luffy");
	f1.setFlightDetail(102,30);
	f1.bookSeat("Zoro");
}

}