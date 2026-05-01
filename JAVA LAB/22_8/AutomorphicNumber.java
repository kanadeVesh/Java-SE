/*Question 3: Automorphic Number Checker
--------------------------------------
Write a Java program with the following requirements:
- Class Name: AutomorphicNumber
- Create a static method: checkAutomorphic(int number) with return type void
- A number is Automorphic if its square ends with the same digits as the number
- Print whether the number is Automorphic or not

Sample Input/Output:
Enter number: 25
25^2 = 625
25 is an Automorphic Number
*/

class AutomorphicNumber{
	public static void checkAutomorphic(int number){
		int square=(int)Math.pow(number,2);
		int temp=number,count=0;
		int end=0;
		
		while(temp!=0){
			count++;
			temp/=10;
		}
		
		end=square%(int)Math.pow(10,count);
		if(end==number){
			System.out.println(number+" is an Automorphic Number");
		}else{
			System.out.println(number+" is not an Automorphic Number");
		}
	}
	public static void main(String[] args){
		 checkAutomorphic(93766); 
        checkAutomorphic(25);   
        checkAutomorphic(5);    
	}
}