package com.nit.mobileFunctions;

public class Bsnl implements SIM {
private double balance;
	@Override
	public void recharge(double amount) {
		balance+=amount;
		System.out.println("Bsnl sim Recharge successful");
		currentBalance();

	}

	@Override
	public void currentBalance() {
		System.out.println("Existing balance in bsnl sim:"+balance);

	}

	@Override
	public String call(long mn) {
		return """
				BSNL: All lines are busy plz dial after some time
				""";
	}

	@Override
	public String sms(long mn, String msg) {
		return"Airtel: your msg send successfully";
	}

}
