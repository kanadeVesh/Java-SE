package com.nit.exceptionHandling.lab;

public class ATMOutofCash {
public static void main(String[] args) {
	ATM atm=new ATM(2000);
	atm.withdraw(25000);
}
}
class ATM{
	int availCash;
	ATM(int availCash){
		this.availCash=availCash;
	}
	
	public void withdraw(int amount) {
	   try {
		   if(amount<=availCash) {
			   System.out.println("Transaction Successful. (available balance "+(availCash-amount)+" )");
		   }else {
			   throw new ATMOutOfCashEException("ATMOutOfCashException: ATM has insufficient cash (Available: "+availCash+" )");
		   }
	   }
	   catch(ATMOutOfCashEException e) {
		   System.out.println(e.getMessage());
	   }
	}
}
class ATMOutOfCashEException extends Exception{
	ATMOutOfCashEException(String message){
		super(message);
	}
}
