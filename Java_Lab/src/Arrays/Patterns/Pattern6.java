package Arrays.Patterns;
public class Pattern6 {
public static void main(String[] args) {
	int num=5;
	for(int i=1;i<=4;i++) {
		for(int j=1;j<=5;j++) {
			System.out.print(num+" ");
			num=num+5;
		}
		System.out.println();
	}
}
}
