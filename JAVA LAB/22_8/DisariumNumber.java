/*Question 2: Disarium Number Checker
-----------------------------------
Write a Java program with the following requirements:
- Class Name: DisariumNumber
- Create a static method: checkDisarium(int number) with return type void
- A number is called Disarium if sum of its digits powered with their positions is equal to the number itself
- Print whether the number is a Disarium number or not

Sample Input/Output:
Enter number: 175
1^1 + 7^2 + 5^3 = 175
175 is a Disarium Number
*/

class DisariumNumber{
  public static void checkDisarium(int number){
	  int temp=number;
	  int digit=0;
	  int count=1;
	  int rev=0;
	  int sum=0;
	  while(temp!=0){
		  digit=temp%10;
		  rev=(rev*10)+digit;
		  temp=temp/10;
	  }
	    while(rev!=0){
			sum+= (int)Math.pow(rev%10,count++);
			 rev=rev/10;
		}
		if(sum==number){
			System.out.println(number+" is a Disarium Number");
		}
		
  }
  
  public static void main(String[] args){
	  checkDisarium(175);
  }
}