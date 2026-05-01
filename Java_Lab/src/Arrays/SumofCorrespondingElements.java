package Arrays;
import java.util.Scanner;
public class SumofCorrespondingElements {
	 public static void findCorrespondingElement(int a[],int b[]){
	        int c[]=new int[5];
	        int p=0;
	        for(int i=0;i<c.length;i++){
	            c[i]=a[p]+b[p];
	            p++;
	        }
	        System.out.print("C: ");
	        for(int i=0;i<c.length;i++){
	            System.out.print(c[i]+" ");
	        }
	    }
	    public static void main(String[]args){
	        Scanner sc=new Scanner(System.in);
	        int a[]=new int[5];
	        int b[]=new int[5];
	         
	         for(int i=0;i<a.length;i++){
	            a[i]=sc.nextInt();
	         }
	          for(int i=0;i<b.length;i++){
	            b[i]=sc.nextInt();
	         }
	         findCorrespondingElement(a,b);
	    }
}
