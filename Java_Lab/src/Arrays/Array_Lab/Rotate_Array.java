package Arrays.Array_Lab;

public class Rotate_Array {
   public static void RotateRight(int arr[],int steps) {
	   
	   while(steps!=0) {
		   int temp=arr[arr.length-1];
		   for(int i=arr.length-1;i>0;i--) {
			   arr[i]=arr[i-1];
		   }
		   arr[0]=temp;
		   steps--;
		  }
	   for(int i=0;i<arr.length;i++) {
		   System.out.print(arr[i]+" ");
	   }
   }
public static void RotateLeft(int arr[],int steps) {
	   
	   while(steps!=0) {
		   int temp=arr[0];
		   for(int i=0;i<arr.length-1;i++) {
			   arr[i]=arr[i+1];
		   }
		   arr[arr.length-1]=temp;
		   steps--;
		  }
	   for(int i=0;i<arr.length;i++) {
		   System.out.print(arr[i]+" ");
	   }
   }
   
   public static void main(String[] args) {
	int arr[]= {1, 2, 3, 4, 5};
	int steps=2;
//	RotateRight(arr, steps);
	RotateLeft(arr, steps);
}
   
}
