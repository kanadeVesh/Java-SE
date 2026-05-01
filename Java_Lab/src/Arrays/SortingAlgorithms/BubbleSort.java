package Arrays.SortingAlgorithms;
import java.util.Scanner;
public class BubbleSort {
    public static void sort(int arr[]) {
    	for(int i=0;i<arr.length-1;i++) {
    		for(int j=0;j<=arr.length-i-2;j++) {
    			if(arr[j]>arr[j+1]) {
    				int temp=arr[j];
    				arr[j]=arr[j+1];
    				arr[j+1]=temp;
    			}
    		}
    	}
    	for(int i=0;i<arr.length;i++) {
    		System.out.print(arr[i]+" ");
    	}
    }
    
    public static void main(String []args) {
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter the elements of array");
    	int arr[]=new int[5];
    	for(int i=0;i<arr.length;i++) {
    		arr[i]=sc.nextInt();
    	}
    	sort(arr);
    }
}
