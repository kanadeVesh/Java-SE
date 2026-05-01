/*
Question 4: Perfect Number Checker
----------------------------------
Write a Java program with the following requirements:
- Class Name: PerfectNumber
- Create a static method: checkPerfect(int number) with return type void
- A number is Perfect if the sum of its proper divisors (excluding itself) equals the number
- Print whether the number is Perfect or not

*/

class PerfectNumber{
   public static void checkPerfect(int number){
	   int sum=0;
	   int temp=number;
	   for(int i=1;i<=temp/2;i++){
		   if(number%i==0){
			   sum+=i;
		   }
	   }
	   if(sum==number){
		   System.out.println("Given number is prefect number");
	   }else{
		     System.out.println("Given number is not prefect number");
	   }
   }
   public static void main(String[] args){
	  
	   checkPerfect(4364);
   }
}