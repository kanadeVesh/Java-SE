/*Q2. Mobile Number Masking
For privacy, a mobile app wants to display a user’s phone number in reverse order
when sending a one-time password (OTP).
Write a program to print every digit of a given number in reverse order.
Class Name: MobileMask
Method Name: reverseDigits(int number)
Return Type: void
Variable Suggestion: digit, reversedNumber*/

class MobileMask{
        public static void reverseDigits(int number){
			int temp=number;
			int reverse=0;
			
			while(temp!=0){
				reverse=temp%10;
				System.out.print(reverse);
				temp=temp/10;
			}
		}
		public static void main(String[] args){
			reverseDigits(123456789);
		}
}