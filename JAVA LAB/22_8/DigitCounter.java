/*
Question 6: Count the Digits
-----------------------------
Write a Java program with the following requirements:
- Class Name: DigitCounter
- Create a static method: countDigits(int number) with return type void
- Count the number of digits in the given number
- Print the result

Sample Input/Output:
Enter number: 98765
Number of digits = 5

*/

class DigitCounter{
    public static void countDigits(int number){
		int temp=number,count=0;
		while(temp!=0){
			temp=temp/10;
			count++;
		}
		System.out.println(count);
	}
	public static void main(String[] args){
      countDigits(12345678);
}
}