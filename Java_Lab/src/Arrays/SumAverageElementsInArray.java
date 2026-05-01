package Arrays;
import java.util.Scanner;
public class SumAverageElementsInArray {
	public static void calculateSumAndAverage(int arr[]){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        double average=sum*(arr.length/100.0);
        System.out.println("Sum of elements = "+sum);
        System.out.printf("Average of elements = %.2f",average);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
       int arr[]=new int[10];
       for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
       }
       calculateSumAndAverage(arr);
    }
}
