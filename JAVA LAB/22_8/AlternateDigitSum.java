/*
Write a Java program with the following requirements:
- Class Name: AlternateDigitSum
- Create a static method: addAlternate(int number) with return type void
- Add digits alternately (skip one digit)
- Print the result
Sample Input/Output:
Enter number: 12345
Alternate digits sum = 1 + 3 + 5 = 9

*/
class AlternateDigitSum{
public static void addAlternate(int number){
	int temp=number;
	int digit=0,digit2=0;
	int sum=0,rev=0;
	int count=0;
	while(temp!=0){
		digit=temp%10;
		rev=(rev*10)+digit;
		temp=temp/10;		
	}
	System.out.println(rev);
	
	while(rev!=0){
		digit2=rev%10;
		rev=rev/10;
		count++;
		if(count%2!=0){
			sum+=digit2;
		}
		
	}
	System.out.println("Alternate digits sum ="+sum);
}
public static void main(String[] args){
	addAlternate(5476835);//1+3+5+8+1
}
}