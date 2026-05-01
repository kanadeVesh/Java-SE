/*
Q6. Reversing Train Ticket Numbers
At a railway counter, ticket numbers need to be reversed for cross-checking against
a fraud database.
Write a program to reverse a number.
Class Name: TicketReverser
Method Name: reverseNumber(int number)
Return Type: void
Variable Suggestion: digit, reversed
*/

class TicketReverser{
    public static void reverseNumber(int number){
			int temp=number;
			int reverse=0;
			
			while(temp!=0){
				reverse=temp%10;
				System.out.print(reverse);
				temp=temp/10;
			}
		}
		public static void main(String[] args){
			reverseNumber(123456);
		}
}