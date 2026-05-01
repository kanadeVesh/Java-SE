import java.util.Scanner;
class Bank_Account_Management{
	static Scanner sc=new Scanner(System.in);
    int accNo;
    double balance;
    double depositeAmount;
    static int count;
	double withdrawAmount;
	int c;
    
    public void deposit(){
        count++;
        this.c=count;
        System.out.println("Enter accNo for Account "+c+":");
        this.accNo=sc.nextInt();
         System.out.println("Enter Initial Balance for Account "+c+":");
         this.balance=sc.nextDouble();
         System.out.println("Enter deposite amount:");
         this.depositeAmount=sc.nextDouble();
         this.balance=this.balance+this.depositeAmount;
    }
    public void withdraw(){
		int c=this.c;
        System.out.println("Enter withdraw amount");
        this.withdrawAmount=sc.nextDouble();
        if(this.balance>this.withdrawAmount){
            this.balance=this.balance-this.withdrawAmount;
        }
		 }

        public void displayBalance(){
            int c=this.c;
            System.out.println("----Operation on Acc "+c+"-----");
            System.out.println("Deposited "+this.depositeAmount+" for "+ "Account"+c);
              System.out.println("Account number: "+this.accNo+"|"+"Balance"+this.balance);
              System.out.println("Withdrawn : "+this.withdrawAmount+"from"+"Account "+accNo);
			  System.out.println("Account Number:"+accNo+" | "+"Balance:"+this.balance);
        }
		
		public static void main(String []args){
			Bank_Account_Management b1=new Bank_Account_Management();
			Bank_Account_Management b2= new Bank_Account_Management(
			
			b1.deposit();
			b1.withdraw();
			b2.deposit();
			b2.withdraw();
			
			b1.displayBalance();
			b2.displayBalance();
			
			
		}
   
}