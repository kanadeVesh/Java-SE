/*
Q8. Odd Position Digit Sum – Banking Check
Similarly, another check requires the sum of digits at odd places.
Write a program to print the sum of digits at odd places.
Class Name: OddDigitSum
Method Name: sumOddPosition(int number)
Return Type: void
Variable Suggestion: sum, position
*/
class OddDigitSum{
	public static void sumEvenPosition(int number){
		int reverse=0;
        int temp=number;
		int sum=0;
		int position=0;
		
		while(temp!=0){
			int digit=temp%10;
			reverse=(reverse*10)+digit;
			temp=temp/10;
		}
		
		while(reverse!=0){
			int digit= reverse%10;
			position++;
			if(position%2!=0){
				sum+=digit;
			}
			reverse=reverse/10;
		}
		System.out.println(sum);
	}
	
	public static void main(String [] args){
		sumEvenPosition(123456);
	}
}