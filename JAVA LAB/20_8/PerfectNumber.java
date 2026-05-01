/*
Q12. Perfect Number – Ancient System
In ancient number theory, certain numbers are called perfect numbers if the sum of
their divisors equals the number itself. A research app needs to verify this.
Write a program to check whether a number is perfect or not.
Class Name: PerfectNumber
Method Name: isPerfect(int number)
Return Type: void
Variable Suggestion: sumOfDivisors
*/

class PerfectNumber{
    public static void isperfect(int n){
		int sum=0;
		for(int i=1;i<=n/2;i++){
			if(n%i==0){
				sum+=i;
			}
		}
		if(sum==n){
			System.out.println(n+" is perfect number");
		}else{
			System.out.println(n+" is not perfect number");
		}
		
	}
	public static void main(String[] args){
		isperfect(6);
	}
}