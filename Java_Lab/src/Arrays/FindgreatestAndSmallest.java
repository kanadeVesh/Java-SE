package Arrays;
import java.util.Scanner;
public class FindgreatestAndSmallest {
	    public static void isLargestAndSmallest(int arr[]){
	        int largest=arr[0];
	        int smallest=arr[0];
	        for(int i=1;i<arr.length;i++){
	            if(arr[i]>largest){
	                largest=arr[i];
	            }
	            if(arr[i]<smallest){
	                smallest=arr[i];
	            }
	        }
	        System.out.println("Largest: "+largest);
	        System.out.println("Smallest: "+smallest);


	    }
	    public static void main(String[] args){
	        Scanner sc=new Scanner(System.in);
	        int arr[]=new int[10];
	        for(int i=0;i<arr.length;i++){
	            arr[i]=sc.nextInt();
	        }
	        isLargestAndSmallest(arr);
	    }
	} 

