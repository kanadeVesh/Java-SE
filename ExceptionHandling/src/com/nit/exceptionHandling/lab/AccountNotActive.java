package com.nit.exceptionHandling.lab;

public class AccountNotActive {
public static void main(String[] args) {
	Account a=new Account("active");
	a.performTransaction("withdraw");
}
}
class Account{
	String status;
	Account(String status){
		this.status=status;
	}
	
	public void performTransaction(String action) {
		try {
			if(status.equals("active")) {
				System.out.println("Transaction successful "+action);
			}
			else {
				throw new AccountInactiveException("AccountInactiveException: Cannot perform Deposit, as the account is inactive");
			}
		}
		catch(AccountInactiveException e) {
			System.out.println(e.getMessage());
		}
	}
}

class AccountInactiveException extends Exception{
	AccountInactiveException(String message){
		super(message);
	}
}
