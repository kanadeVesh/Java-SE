package Arrays.Array_Lab;
import java.util.Scanner;
public class ReverseOfArray {
    public static void reverseArr(int arr[]) {
    	   for(int i=arr.length-1;i>=0;i--) {
    		   System.out.print(arr[i]+" ");
    		   }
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
		reverseArr(arr);
		
	}
}
