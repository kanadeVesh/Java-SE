/*
Q2. Swap two numbers without using third variable.

Class Name: SwapWithoutTemp
Attributes:
private int num1;
private int num2;
*/
 import java.util.Scanner;
 class SwapWithoutthirdv{
    public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		
		n1 = n1 + n2;
        n2 = n1 - n2;
        n1 = n1 - n2;
		
		System.out.println(n1);
		System.out.println(n2);
		
	}
 }