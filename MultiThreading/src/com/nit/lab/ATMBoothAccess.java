package com.nit.lab;

public class ATMBoothAccess {

}

class ATMBooth{
	boolean isOccupied=false;
	
	public synchronized void useAtm(String user) {
		while(isOccupied) {
			System.out.println(user+" is waiting Outside");
			
		}
	}
}
