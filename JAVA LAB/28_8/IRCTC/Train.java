/*
4. IRCTC (Train Ticket Booking System)

Scenario: IRCTC tracks tickets booked per train. Each train remembers only the 
last passenger name and age.
Create a class Train with:
An instance variable trainName.
An instance variable lastPassengerName.
An instance variable lastPassengerAge.
A static variable totalBookings.

A method bookTicket(String name, int age) that updates passenger details and
increments bookings.
Question: Write code to book passengers for two different trains and show the
updated counters.


*/

class Train{
   String trainName;
   String lastPassengerName;
   int lastPassengerAge;
   static int totalBookings;
   
   public void bookTicket(String passengerName,int age,String trainName){
	   this.lastPassengerName=passengerName;
	   this.lastPassengerAge=age;
	   this.trainName=trainName;
	   
	   totalBookings++;
	   
	   System.out.println("last passenger Name:"+this.lastPassengerName);
	    System.out.println("last passenger Age:"+this.lastPassengerAge);
		System.out.println("train Name:"+this.trainName);
		System.out.println("Total Bookings:"+totalBookings);
	   
	   
   }
   
   public static void main(String []args){
	   Train t=new Train();
	   Train t1=new Train();
	   
	   t.bookTicket("Shreyash",22,"HSR sf");
	   t1.bookTicket("yash",22,"HSR express");
   }
   
   
   
}