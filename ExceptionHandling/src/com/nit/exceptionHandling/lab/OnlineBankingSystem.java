package com.nit.exceptionHandling.lab;

public class OnlineBankingSystem {
  public static void main(String[] args) {
	Savings saving =new Savings(1200,123452111L,1000,200);
	Current current=new Current(650,12345667L,1200,200);
	saving.deposit(200);
	saving.withdraw(1000);
	System.out.println();
	
	current.withdraw(800);
	
}
}

interface AccountOperation{
	void deposit(double amount);
	void withdraw(double amount);
}

abstract class BankAcc implements AccountOperation{
	private double balance;
	private long accNo;
	private double withdrawlimit;
	private double overDraftLimit;
	public BankAcc(double balance, long accNo, double withdrawlimit, double overDraftLimit) {
		this.balance = balance;
		this.accNo = accNo;
		this.withdrawlimit = withdrawlimit;
		this.overDraftLimit = overDraftLimit;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public long getAccNo() {
		return accNo;
	}
	public void setAccNo(long accNo) {
		this.accNo = accNo;
	}
	public double getWithdrawlimit() {
		return withdrawlimit;
	}
	public void setWithdrawlimit(double withdrawlimit) {
		this.withdrawlimit = withdrawlimit;
	}
	public double getOverDraftLimit() {
		return overDraftLimit;
	}
	public void setOverDraftLimit(double overDraftLimit) {
		this.overDraftLimit = overDraftLimit;
	}
	
}

class Savings extends BankAcc{
	public Savings(double balance, long accNo, double withdrawlimit, double overDraftLimit) {
		super(balance, accNo, withdrawlimit, overDraftLimit);
		
	}
	
	@Override
	public void deposit(double amount) {
		try {
			if(amount>0) {
				setBalance(getBalance()+amount);
			}else {
				throw new IllegalArgumentException();
			}
		}
		catch(IllegalArgumentException e) {
			System.out.println("Enter valid Amount");
		}
		
	}
	
	@Override
	public void withdraw(double amount) {
		try {
			if(amount<=getWithdrawlimit()) {
				setBalance(getBalance()-amount);
				System.out.println("Withdraw Successful");
				System.out.println("remaining Balance: "+getBalance());
			}else {
				throw new InsufficientBalanceException("Insufficient funds enter valid amount");
			}
		} catch (InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}
	
}

class Current extends BankAcc{
	public Current(double balance, long accNo, double withdrawlimit, double overDraftLimit) {
		super(balance, accNo, withdrawlimit, overDraftLimit);
	}
	
	@Override
	public void deposit(double amount) {
		try {
			if(amount>0) {
				setBalance(getBalance()+amount);
			}else {
				throw new IllegalArgumentException();
			}
		}
		catch(IllegalArgumentException e) {
			System.out.println("Enter valid Amount");
		}
		
	}
	
	@Override
	public void withdraw(double amount) {
		
		try {
			if(amount>0) {
				if(amount > getBalance() + getOverDraftLimit()) {
					throw new OverdrftLimitExceededException("OverdrftLimitExceeded please enter valid amount");
				}else {
					setBalance(getBalance()-amount);
					System.out.println("Withdraw successful: Remaining balance: ("+getBalance()+" )");
					
				}
			}else {
				throw new IllegalArgumentException("Enter valid amount");
			}
		}catch(OverdrftLimitExceededException  | IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}
}

class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String msg){
		super(msg);
	}
}

class OverdrftLimitExceededException extends Exception{
	OverdrftLimitExceededException(String msg){
		super(msg);
	}
}

