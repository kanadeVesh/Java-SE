package Arrays.SortingAlgorithms;
import java.util.Scanner;
public class HalfAscHalfDescSort1 {
	public static void sort(int arr[]){
        int count=0;
        for(int i=0;i<arr.length/2;i++){
              for(int j=0;j<arr.length/2-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp; 
                }
              }
               count=i;
        }
        for(int i=0;i<arr.length/2;i++){
            for(int j=count+1;j<arr.length-i-1;j++){
                if(arr[j]<arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
          } 
    }
    System.out.println("Array after arranging:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        }
    public static void main(String []args){
        int arr[]=new int[10];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        sort(arr);
    }
}
