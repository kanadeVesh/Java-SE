package Patterns;
//Q9 . Write a program in Java to display the following pattern:
//5 
//4 4 
//3 3 3 
//2 2 2 2 
//1 1 1 1 1
public class Pattern9 {
public static void main(String[] args) {
	int c=5;
	for(int i=1;i<=5;i++) {
		for(int j=1;j<=i;j++) {
			System.out.print(c+" ");
		}
		c--;
		System.out.println();
	}
}
}
