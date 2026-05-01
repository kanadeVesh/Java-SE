package Arrays.SortingAlgorithms;
import java.util.Scanner;
public class HalfAscHalfDescSort2 {
	    public static void main(String[] args){
	        Scanner sc = new Scanner(System.in);
	            int[] arr = new int[10];
	            int n = arr.length;
	            for(int i = 0; i < n; i++){
	                arr[i] = sc.nextInt();
	            }

	            for(int i = 0; i < n; i++){
	                for( int j = 0; j < n/2; j++){
	                    if(arr[j] > arr[j + 1]){
	                        int temp = arr[j];
	                        arr[j] = arr[j + 1];
	                        arr[j + 1] = temp;
	                    }
	                }

	                for( int j = n/2; j < n -i-1; j++){
	                    if(arr[j] < arr[j + 1]){
	                        int temp = arr[j];
	                        arr[j] = arr[j + 1];
	                        arr[j + 1] = temp;
	                    }
	                }
	            }

	            System.out.println("Array after arranging:");
	            for(int i = 0; i < n; i++){
	                System.out.print(arr[i]+" ");
	            }
	        sc.close();
	    }
	}
