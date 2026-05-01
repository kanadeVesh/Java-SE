import java.util.Scanner;
class BankManagementSystem{
   public static void main(String []args){
	   BankingTransaction bt=new BankingTransaction();
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter account holder name: ");
	   String accountHolder= sc.nextLine();
	   System.out.println("Enter balance");
       double balance= sc.nextDouble();
	   System.out.println("Enter deposite amount:");
       double depositAmount= sc.nextDouble();
	    System.out.println("Enter withdraw amount:");
       double withdrawAmount= sc.nextDouble();
	   
	   bt.addInput(accountHolder,balance);
	   bt.deposit(depositAmount);
	   bt.withdraw(withdrawAmount);
	   bt.displayBalance();
   }
}