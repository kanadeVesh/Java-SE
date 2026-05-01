package com.nit.mobileFunctions;

public class Airtel implements SIM{
  private double balance;
	@Override
	public void recharge(double amount) {
		balance+=amount;
		System.out.println("Airtel sim Recharge successful");
		currentBalance();
	}
	
	@Override
	public void currentBalance() {
		System.out.println("Airtel sim existing balance: "+balance);
	}
	
	@Override
	public String call(long mn) {
		return """
				Airtel: the number you are calling is currently busy 
				please dial after somer time.
				""";
	}
	
	@Override
	public String sms(long mn,String msg) {
		return"Airtel: your msg send successfully";
	}
	
}
