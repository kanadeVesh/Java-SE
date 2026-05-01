/*
Question 8: Find the Digits
----------------------------
Write a Java program with the following requirements:
- Class Name: DigitFinder
- Create a static method: findDigits(int number) with return type void
- Print all digits of the number separately

Sample Input/Output:
Enter number: 1234
Digits are: 1 2 3 4

*/

class DigitFinder{
    public static void findDigits(int n){
		int temp=n;
		int digit=0,rev=0,digit2=0;
		
		while(temp!=0){
			digit=temp%10;
			rev=(rev*10)+digit;
			temp/=10;
		}
		while(rev!=0){
			digit2=rev%10;
			System.out.print(digit2+" ");
			rev/=10;
		}
	}
	
	public static void main(String[] args){
		findDigits(1234);
	}
}