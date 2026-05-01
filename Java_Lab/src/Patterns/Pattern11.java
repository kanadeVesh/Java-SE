package Patterns;
//Q11 . Write the program in Java to display the following pattern:
//9
//7 9
//5 7 9
//3 5 7 9
//1 3 5 7 9
public class Pattern11 {
   public static void main(String[] args) {
	   int num =9;
	for(int i=1;i<=5;i++) {
		int n=num;
		for(int j=1;j<=i;j++) {
			System.out.print(n+" ");
			n+=2;
		}
		num-=2;
		System.out.println();
	}
}
}
