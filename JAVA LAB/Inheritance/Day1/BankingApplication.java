class BankAccount
{
	String accHolderName;
	long accNo;
	
	BankAccount(String accHolderName,long accNo){
		this.accHolderName=accHolderName;
		this.accNo=accNo;
	}
	
	public void displayDetails(){
		System.out.println("AccountHolder Name:"+accHolderName);
		System.out.println("Account Number::"+accNo);
	}
}

class SavingsAccount extends BankAccount
{
	double balance;
	double intrestRate;
	
	SavingsAccount(String accHolderName,long accNo,double balance,double intrestRate){
		super(accHolderName,accNo);
		this.balance=balance;
		this.intrestRate=intrestRate;
	}
	public void displaySavingDetails(){
		displayDetails();
		System.out.println("Balance:"+balance);
		System.out.println("ROI:"+intrestRate);
	}
}

class FixedDepositAccount extends SavingsAccount
{
	double depositAmount;
	int lockPeriod;
	
	FixedDepositAccount(String accHolderName,long accNo,double balance,double intrestRate,double depositeAmount,int lockPeriod){
		super(accHolderName,accNo,balance,intrestRate);
		this.depositAmount=depositAmount;
		this.lockPeriod=lockPeriod;
	}
	
	public void displayFixedDepositAccountDetails(){
		displaySavingDetails();
		System.out.println("depositAmount:"+depositAmount);
		System.out.println("LockInPeriod IN month:"+lockPeriod);
	}

}

class BankingApplication
{
	public static void main(String[] args){
		FixedDepositAccount fixDepositAccount=new FixedDepositAccount("Shreyash",2341238462L,50000,7,10000,9);
		fixDepositAccount.displayFixedDepositAccountDetails();
	}
}
