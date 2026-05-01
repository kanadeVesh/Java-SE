package Patterns;
//Q6 . Write the program in Java to display the following pattern:
//1 3 5 7 9
//1 3 5 7
//1 3 5
//1 3
//1
public class Pattern6 {
public static void main(String[] args) {
	
	for(int i=1;i<=5;i++) {
		int n=1;
		for(int j=5;j>=i;j--) {
			System.out.print(n+" ");
			n=n+2;
		}
		System.out.println();
	}
}
}
