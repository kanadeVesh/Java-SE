package Arrays;
import java.util.Scanner;
public class MergeArraysbyPositionType {
	public static void main(String[] args){
        int a[]=new int[5];
        int b[]=new int[5];
        int c[]=new int[10];
        int p=1;
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
         for(int i=0;i<b.length;i++){
            b[i]=sc.nextInt();
        }
        int k=0;
        for(int i=0;i<a.length;i++){
           c[k++] = a[i];
           c[k++] = b[i]; 
        }
        System.out.print("C: ");
        for(int i=0; i<10; i++){
            System.out.print(c[i]+" ");
        }
    }
}
