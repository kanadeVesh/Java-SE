package Arrays.Array_Lab;
import java.util.Scanner;
public class SortingArrayUsingUserDefinedLogic {
    public static int[] sortAscending(int arr[]) {
    	for(int i=0;i<arr.length-1;i++) {
    		for(int j=0;j<=arr.length-2-i;j++) {
    			if(arr[j]>arr[j+1]) {
    				int temp=arr[j];
    				arr[j]=arr[j+1];
    				arr[j+1]=temp;
    			}
    			
         }
     }
    
    	return arr;
    	}
 
    public static int[] sortDescending(int arr[]) {
    	for(int i=0;i<arr.length;i++) {
    		for(int j=0;j<=arr.length-2-i;j++) {
    			if(arr[j]<arr[j+1]) {
    				int temp=arr[j];
    				arr[j]=arr[j+1];
    				arr[j+1]=temp;
    			}
         }
     }
    	return arr;
    	}
 
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter elements");
        int arr[]=new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int[] a=sortAscending(arr);
        int b[]=sortDescending(arr);
        for(int i=0;i<arr.length;i++) {
        	System.out.print(a[i]+" ");
        }
        System.out.println();
        for(int e : b) {
        	System.out.print(e+" ");
        }
    }
}
