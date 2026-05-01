package com.nit.mobileFunctions;

public class Vi implements SIM{
	private double balance;
	@Override
	public void recharge(double amount) {
		balance+=amount;
		System.out.println("Vi sim Recharge successful");
		currentBalance();

	}

	@Override
	public void currentBalance() {
		System.out.println("Existing balance in VI sim:"+balance);

	}

	@Override
	public String call(long mn) {
		return """
				VI: the number you are dialing is unreachable please try again some time
				""";
	}

	@Override
	public String sms(long mn, String msg) {
		if(balance<=0) {
			return"Error: low balance";
		}else {
			return"VI: Your msg send successfully";
		}
	}

}
