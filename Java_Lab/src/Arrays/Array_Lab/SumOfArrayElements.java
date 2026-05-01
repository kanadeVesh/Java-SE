package Arrays.Array_Lab;
import java.util.Scanner;
public class SumOfArrayElements {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n");
		int n=sc.nextInt();
		if(n<0) {
			System.out.println("Error...Negative size");
			System.exit(n);
		}else if(n==0) {
			System.out.println("Error...Array size is 0");
			System.exit(n);
		}
		int arr[]=new int[n];
		System.out.println("Enter elements in Array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		sum(arr);
				
	}
	public static void sum(int arr[]) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		System.out.println("Sum:"+sum);
	}
}
