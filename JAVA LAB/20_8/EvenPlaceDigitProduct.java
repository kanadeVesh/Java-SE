/*
Q9. Even Place Digit Product – Lottery Code
A lottery ticket’s secret value is based on the product of digits at even places.
Write a program to print the product of digits at even places.
Class Name: EvenDigitProduct
Method Name: productEvenPosition(int number)
Return Type: void
Variable Suggestion: product, position

*/
class EvenPlaceDigitProduct{
	public static void sumEvenPosition(int number){
		int reverse=0;
        int temp=number;
		int product=1;
		int position=0;
		
		while(temp!=0){
			int digit=temp%10;
			reverse=(reverse*10)+digit;
			temp=temp/10;
		}
		
		while(reverse!=0){
			int digit= reverse%10;
			position++;
			if(position%2==0){
				product*=digit;
			}
			reverse=reverse/10;
		}
		System.out.println(product);
	}
	
	public static void main(String [] args){
		sumEvenPosition(123456);
	}
}