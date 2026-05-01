package Arrays.Array_Lab;
import java.util.Arrays;
import java.util.Scanner;
public class ReadingAndPrintingArray {
   
	public static void usingForLoop(int arr[]) {
		System.out.println("Using for Loop:");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
	public static void usingForEach(int arr[]) {
		System.out.println("Using For each Loop");
		for(int element : arr) {
			System.out.print(element+" ");
		}
	}
	
	public static void usingToString(int arr[]) {
		System.out.println("using toStringMethod:");
		System.out.println(Arrays.toString(arr));
	}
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
		usingForEach(arr);
		usingForLoop(arr);
		usingToString(arr);
		
		
		
		
	}
}
