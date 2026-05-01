package com.nit.exceptionHandling.lab;

public class ExceedDailyLimit {
public static void main(String[] args) {
	BankAccount a=new BankAccount(10000);
	a.withdraw(15000);
}
}

class BankAccount{
	int dailyLimit;
	BankAccount(int dailyLimit){
		this.dailyLimit=dailyLimit;
	}
	
	public void withdraw(int amount) {
		try {
			if(amount>=dailyLimit) {
				throw new DailyLimitExceededException("DailyLimitExceededException: Withdraw "+amount+" exceeds limit "+dailyLimit);
			}else {
				System.out.println("Transaction SuccessFul");
			}
		}
		catch(DailyLimitExceededException e) {
			System.out.println(e.getMessage());
		}
	}
}


class DailyLimitExceededException extends Exception{
	DailyLimitExceededException(String message){
		super(message);
	}
}