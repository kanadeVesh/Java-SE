package Arrays;
import java.util.Scanner;
public class SumofEvenNumbersInOddPositions {
	public static void sum(int arr[]){
        int sum=0;
        for(int i=0;i<arr.length;i=i+2){
                if(arr[i]%2==0){
                    sum+=arr[i];
                }
        }
        System.out.println("Sum : "+sum);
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
