/*Q3. Lucky Ticket Checker
In some countries, a bus ticket is considered “lucky” if the sum of its digits is
divisible by 9.
Write a program to calculate the digital sum of a ticket number.
Class Name: TicketChecker
Method Name: digitalSum(int number)
Return Type: void
Variable Suggestion: sum*/

class TicketChecker{
        public static void digitalSum(int n){
			int temp=n;
			int sum=0;
			
			while(temp!=0){
				sum+=temp%10;
				temp=temp/10;
			}
			System.out.println(sum);
		}
		
		public static void main(String[] args){
			digitalSum(56757);
		}
}