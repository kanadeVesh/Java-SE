/*Q4. Game Token Calculation
In a board game, a token’s power is decided by multiplying all digits of the token
number.
Write a program to print the digital product of a number.
Class Name: GameToken
Method Name: digitalProduct(int number)
Return Type: void
Variable Suggestion: product*/

class GameToken{
     public static void digitalProduct(int number){
		 int temp=number;
		 int product=1;
		 
		 while(temp!=0){
			 product*=temp%10;
			 temp=temp/10;
		 }
		 System.out.println(product);
	 }
	 
	 public static void main(String[] args){
		 digitalProduct(555);
	 }
}