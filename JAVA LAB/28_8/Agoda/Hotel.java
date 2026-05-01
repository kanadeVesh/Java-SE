/*
5. Agoda (Hotel Booking Platform)
Scenario: Agoda allows hotels to track bookings. Each hotel only remembers the
last customer who booked.
Create a class Hotel with:
An instance variable hotelName.
An instance variable roomsAvailable.
An instance variable lastCustomerName.
A static variable totalBookingsAcrossAgoda.

Method bookRoom(String customerName, int nights) that updates lastCustomerName, 
reduces rooms, and increments totalBookingsAcrossAgoda.
Question: Show booking from multiple hotels and how the shared booking counter
updates.

*/

class Hotel{
    String hotelName;
	int roomsAvailable;
	String lastCustomerName;
	static int totalBookingsAcrossAgoda;
	
	public void setHotelDetails(String hotelName,int roomsAvailable){
		this.roomsAvailable=roomsAvailable;
		this.hotelName=hotelName;
	}
	public void bookRoom(String cName,int nights){
		if(roomsAvailable>0){
			this.lastCustomerName=cName;
			this.roomsAvailable--;
			totalBookingsAcrossAgoda++;
		}else{
			System.out.println("No room left");
		}
		
		System.out.println("Last customer Name:"+lastCustomerName);
		System.out.println("Hotel Name:"+hotelName);
		System.out.println("rooms available:"+roomsAvailable);
		System.out.println("TotalBooking"+totalBookingsAcrossAgoda);
	}
	
	public static void main(String[] args){
		Hotel h1=new Hotel();
		Hotel h2=new Hotel();
		
		h1.setHotelDetails("raijeera",30);
		h1.bookRoom("Shreyash",10);
		h2.setHotelDetails("raijeera",40);
		h2.bookRoom("yash",10);
		
	}
}