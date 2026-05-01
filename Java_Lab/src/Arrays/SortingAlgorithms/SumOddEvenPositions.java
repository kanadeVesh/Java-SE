package Arrays.SortingAlgorithms;
import java.util.Scanner;
public class SumOddEvenPositions {
	public static void sum(int arr[]){
        int evensum=0;
        int oddsum=0;
       
        for(int i=0;i<arr.length;i++){
          if((i+1)%2==0){
            evensum+=arr[i];
          }else{
            oddsum+=arr[i];
          }
        }
         System.out.println("Sum of numbers at odd positions = "+oddsum);
        System.out.println("Sum of numbers at even positions = "+evensum);
       
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[10];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        sum(arr);
    }

}
