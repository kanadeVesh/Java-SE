package Arrays;
import java.util.Scanner;
public class SuperMarketStoreInArray {

	public static void search(int arr[],int itemCode){
        int count=0;
        
        for(int i=0;i<arr.length;i++){
            if(itemCode==arr[i]){
                count++;
            }
        }
        if(count<=0){
             System.out.println("Item code "+itemCode+" was not sold today.");
        }else{
           System.out.println("Item code "+itemCode+" was sold "+count+" times.");
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int itemCode=sc.nextInt();
        search(arr,itemCode);
    }
}
