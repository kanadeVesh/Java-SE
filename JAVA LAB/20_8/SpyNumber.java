/*
Q5. Spy Number Security
A security system accepts only special “Spy Codes” where the sum of the digits equals
the product of the digits.
Write a program to check whether a number is a Spy Number.
Class Name: SpyNumber
Method Name: isSpyNumber(int number)
Return Type: void
Variable Suggestion: sum, product
*/

class SpyNumber{
     public static void isSpyNumber(int number){
		 int temp=number;
		 int sum=0;
		 int product=1;
		 
		 while(temp!=0){
			 sum+=temp%10;
			 product*=temp%10;
			 temp=temp/10;
		 }
		 if(sum==product){
			 System.out.println("given number is spy number");
		 }else{
			 System.out.println("given number is not spy number");
		 }
	 }
	 
	 public static void main(String[] args){
		 isSpyNumber(1124);
	 }
}