class BankTransaction{
   public static void withdraw(long cardNo){
     System.out.println("Withdraw with card");
   }
   public static void withdraw(String userName){
      System.out.println("Withdraw with User Name");
   }
   public static void withdraw(String userName,long aadharCardNo){
      System.out.println("Withdraw with User Name and aadhar card");
   }

   
   public static void main(String []args){
	   withdraw(1233456789L);
	   withdraw("asdf");
	    withdraw("Shreyash",1233456789456L);
   }
}