package Arrays.SortingAlgorithms;
import java.util.Scanner;
public class ArraySortDescending {
	    public static void sort(int arr[]){
	        for(int i=0;i<arr.length-1;i++){
	            for(int j=0;j<=arr.length-2-i;j++){
	                if(arr[j]<arr[j+1]){
	                    int temp=arr[j];
	                    arr[j]=arr[j+1];
	                    arr[j+1]=temp;
	                }
	            }
	            
	        }
	        System.out.println("Numbers in descending order:");
	            for(int i=0;i<arr.length;i++){
	                System.out.print(arr[i]+" ");
	            }
	    }
	    public static void main(String[] args){
	        Scanner sc=new Scanner(System.in);
	        int arr[]=new int[10];
	        for(int i=0;i<arr.length;i++){
	            arr[i]=sc.nextInt();
	        }
	        sort(arr);
	    }
	}

