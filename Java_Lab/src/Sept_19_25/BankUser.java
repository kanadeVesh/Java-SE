package Sept_19_25;

public class BankUser {
	private String holderName;
	private String accountNumber;
	private String branchCode;
	private double balance;
	
	BankUser(String holderName,String accountNumber,String branchCode,double balance){
		this.holderName=holderName;
		this.accountNumber=accountNumber;
		this.branchCode=branchCode;
		this.balance=balance;		
	}
	BankUser(BankUser b,String accountNumber,String branchCode){
		this.holderName=b.holderName;
		this.accountNumber=accountNumber;
		this.branchCode=branchCode;
		this.balance=b.balance;
	}
	
	public String displayDetails() {
		return "AccHoldername:"+holderName+
				"\nAccountNumber:"+accountNumber+
				"\nBranchCode:"+branchCode+
				"\nBalance:"+balance+
				"\n\n";
	}
}
