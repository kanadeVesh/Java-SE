/*Q1. ATM PIN Validation
A bank’s ATM software needs to check how many digits a customer’s PIN has before
processing it.
Write a program to count the digits of a number.
Class Name: PinValidator
Method Name: countDigits(int number)
Return Type: void
Variable Suggestion: digitCount – stores the count of digits.*/

class AtmPinValidation{
   public static void countDigits(int n){
      int temp=n;
	  int count=0;
	  
	  while(temp!=0){
		   temp=temp/10;
		  count ++;	 
	  }
	  System.out.println("digits of number are: "+count);
   }
   
   public static void main(String[] args){
	   countDigits(56789);
   }
}
