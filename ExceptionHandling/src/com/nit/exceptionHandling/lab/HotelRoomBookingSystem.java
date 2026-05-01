package com.nit.exceptionHandling.lab;

public class HotelRoomBookingSystem {
public static void main(String[] args) {
	StandardRoom r1=new StandardRoom(1,550,false);
	StandardRoom r2=new StandardRoom(2,333,false);
	
	DeluxRoom d1=new DeluxRoom(106,6000,false);
	System.out.println("Booking standard Room");
	try {
		r1.bookRoom(5);
		r2.bookRoom(8);
	} catch (InvalidBookingException e) {
		System.out.println(e.getMessage());
	}
	
	System.out.println();
	System.out.println("Booking for delux room");
	try {
		d1.bookRoom(7);
		d1.bookRoom(5);
	}
	catch(RoomUnavailableException e) {
		System.out.println(e.getMessage());
	}
}
}

interface BookingOperation{
	void bookRoom(int days)throws InvalidBookingException,RoomUnavailableException;
	void cancleBooking();
}

abstract class Room implements BookingOperation{
	private int roomNumber;
	private double pricePerNight;
	private boolean isBooked;
	
	Room(int roomNumber,double pricePerNight,boolean isBooked){
		this.roomNumber=roomNumber;
		this.pricePerNight=pricePerNight;
		this.isBooked=isBooked;
	}
	
	public void setRoomNumber(int roomNumber) {
		this.roomNumber=roomNumber;
	}
	public void setPricePerNight(double pricePerNight) {
		this.pricePerNight=pricePerNight;
	}
	
	public void setIsBooked(boolean isBooked) {
		this.isBooked=isBooked;
	}
	public int getRoomNumber() {
		return roomNumber;
	}
	public double getPricePerNight() {
		return pricePerNight;
	}
	public boolean getIsBooked() {
		return isBooked;
	}
	
}

class StandardRoom extends Room{
	public StandardRoom(int roomNumber, double pricePerNight, boolean isBooked) {
		super(roomNumber, pricePerNight, isBooked);	
	}
	@Override
	public void bookRoom(int nights) throws InvalidBookingException{
		if(nights<=7) {
			System.out.println("Booking Successful");
			setIsBooked(true);
		}else {
			throw new InvalidBookingException("Exception: Cannot book more than 7 nights!");
		}
	}
	@Override
	public void cancleBooking() {
		System.out.println("Booking cancle Successfully");
	}
	
}
class DeluxRoom extends Room{
	public DeluxRoom(int roomNumber, double pricePerNight, boolean isBooked) {
		super(roomNumber, pricePerNight, isBooked);
	}
	
	@Override
	public void bookRoom(int nights) throws RoomUnavailableException{
		if(getIsBooked()==false) {
			System.out.println("Booking successful!");
			setIsBooked(true);
		}else {
			throw new RoomUnavailableException("Exception: Room already booked!");
			
		}
		
	}
	@Override
	public void cancleBooking() {
		System.out.println("Booking cancle Successfully");
	}
	  
}

class InvalidBookingException extends Exception{
	InvalidBookingException(String msg){
		super(msg);
	}
}

class RoomUnavailableException extends Exception{
	RoomUnavailableException(String msg){
		super(msg);
	}
}