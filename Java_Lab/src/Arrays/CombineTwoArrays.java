package Arrays;
import java.util.Scanner;
public class CombineTwoArrays {
	public static void combine(int a[],int b[]){
        int c[]=new int[10];
        int p=0;int p1=0;
        for(int i=0;i<c.length;i++){
            if(p<5){
            c[i]=a[p++];
            }else{
                c[i]=b[p1++];
            }
        }
         System.out.print("C: ");
        for(int i=0;i<c.length;i++){
            System.out.print(c[i]+" ");

        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a[]=new int[5];
        int b[]=new int[5];
        for(int i=0;i<a.length;i++){
           a[i]=sc.nextInt();
        }
        for(int i=0;i<b.length;i++){
           b[i]=sc.nextInt();
        }
        combine(a,b);
    }
}
