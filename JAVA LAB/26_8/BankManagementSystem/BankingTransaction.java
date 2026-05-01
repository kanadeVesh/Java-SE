/*
Q2. Simple Banking Transaction
Scenario:
Create a basic banking simulator where a user can deposit and withdraw money.
Requirements:
Variables:
accountHolder (String) -> name of the account holder.
balance (double) -> initial account balance.
depositAmount (double) -> amount to deposit.
withdrawAmount (double) -> amount to withdraw.

Methods:
deposit() -> adds depositAmount to balance.
withdraw() -> subtracts withdrawAmount from balance (if sufficient).
displayBalance() -> prints final balance.

Expected Output Example:
Account Holder: Riya Sharma
Initial Balance: 5000.0
Deposited: 2000.0
Withdrawn: 1500.0
Final Balance: 5500.0
*/

class BankingTransaction{
String accountHolder;
double balance;
double depositAmount;
double withdrawAmount;
double finalBalance;

public void addInput(String accountHolder,double balance){
this.accountHolder=accountHolder;
this.balance=balance;
}

public void deposit(double depositAmount){
    this.depositAmount=depositAmount;
	
}

public void withdraw(double withdrawAmount){
this.withdrawAmount=withdrawAmount;
    if(this.balance>=withdrawAmount){
	this.finalBalance=(this.balance+this.depositAmount)-this.withdrawAmount;
	}else{
	  return;
	}
}

public void displayBalance(){
   System.out.println("Account Holder: "+ accountHolder);
   System.out.println("Initial Balance: "+ balance);
   System.out.println("Deposited: "+ depositAmount);
   System.out.println("Withdraw "+ withdrawAmount);
   System.out.println("Final Balance "+ finalBalance);
   
}
    
}