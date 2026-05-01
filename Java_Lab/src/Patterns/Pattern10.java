package Patterns;
//Q10 . Write the program in Java to display the following pattern:
//9 9 9 9 9
//7 7 7 7 7
//5 5 5 5 5
//3 3 3 3 3
//1 1 1 1 1
public class Pattern10 {
public static void main(String[] args) {
	int c=9;
	for(int i=1;i<=5;i++) {
		for(int j=1;j<=5;j++) {
			System.out.print(c+" ");
		}
		c-=2;
		System.out.println();
	}
}
}
