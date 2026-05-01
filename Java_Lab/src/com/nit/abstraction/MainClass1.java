package com.nit.abstraction;

public class MainClass1 {
   public static void main(String[] args) {
	  Vehicle vehicle[]= {new Car(),new Truck()};
	  
	  for(Vehicle v : vehicle) {
		  v.showType();
	  }
	  new Truck().showHybridFeature();
}
}

class Vehicle{
	public void showType() {
		System.out.println("Type:Generic Vehicle");
	}
}

class Car extends Vehicle{
	@Override
	public void showType() {
		System.out.println("Type:Car");
	}
}

interface ElectricVehicle{
	void showHybridFeature();
}

class Truck extends Vehicle implements ElectricVehicle{
	@Override
	public void showHybridFeature() {
		System.out.println("Truck Hybrid Feature: Electric Assist Enabled");
	}
	@Override
	public void showType() {
		System.out.println("Type: Truck");
	}
}