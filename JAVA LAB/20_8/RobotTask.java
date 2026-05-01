/*
Q11. Factory Robot Assignment
A factory robot is programmed to perform tasks repeatedly. The number of tasks is
determined by factorial of a given input number.
Write a program to calculate the factorial of a number.
Class Name: RobotTask
Method Name: factorial(int number)
Return Type: void
Variable Suggestion: result
*/
class RobotTask{
 public static void factorial(int n){
	int temp=n;
	int product=1;
	
	for(int i=1;i<=temp;i++){
		product*=i;
	}
	System.out.println("Factorial of given number is"+product);
 }
 
 public static void main(String[] args){
	 factorial(5);
 }
}