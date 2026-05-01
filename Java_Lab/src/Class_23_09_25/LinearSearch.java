package Class_23_09_25;
import java.util.Scanner;
public class LinearSearch {
   public static void search(int arr[],int key) {
	   int position=0;
	   int count=0;
	   boolean isFound=false;
	   for(int i=0;i<arr.length;i++) {
		   if(key==arr[i]) {
			   isFound=true;
			   position=i+1;
			   count++;
		   }
	   }
	   if(isFound==true) {
		   System.out.println("key found "+count+"Times");
	   }
   }
   public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your key");
	int key=sc.nextInt();
	int arr[]=new int[10];
	System.out.println("Enter the elements in array");
	for(int i=0;i<arr.length;i++) {
		arr[i]=sc.nextInt();
	}
	search(arr,key);
}
}
