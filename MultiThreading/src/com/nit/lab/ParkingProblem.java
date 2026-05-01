package com.nit.lab;

public class ParkingProblem {
public static void main(String[] args) {
	ParkingSpot p=new ParkingSpot();
	Car car1=new Car(p,"Car A");
	Car car2=new Car(p,"Car B");
	
	car1.start();
	car2.start();
	
}
}

class ParkingSpot{
	boolean isOccupied=false;
	
	public synchronized void parked(String car) {
		while(isOccupied) {
			System.out.println(car+" Waiting OutSide");
			try{
				wait();
				}catch(Exception e){}
		}
		isOccupied=true;
		System.out.println(car+ " Parked");
	}
	
	public synchronized void leftParking(String car) {
		isOccupied=false;
		System.out.println(car+ " Left Parking slot");
		notify();
	}
}

class Car extends Thread{
	ParkingSpot parkingSpot;
	String name;
	
	Car(ParkingSpot parkingSpot,String name){
		this.parkingSpot=parkingSpot;
		this.name=name;
	}
	@Override
	public void run() {
		parkingSpot.parked(name);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		parkingSpot.leftParking(name);
	}
	
}
