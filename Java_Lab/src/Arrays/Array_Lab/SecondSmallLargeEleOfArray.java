package Arrays.Array_Lab;

public class SecondSmallLargeEleOfArray {
     public static int findSecondSmallest(int arr[]) {
    	 int smallest=arr[0];
    	 for(int i=1;i<arr.length;i++) {
    		 for(int j=1;j<arr.length-i;j++) {
    			 if(arr[j]<smallest) {
    				 smallest=arr[j];
    			 } 
    		 }
    		 
    	 }
    	 return smallest;
     }
public static void main(String[] args) {
	int arr[]= {1,2,3,4,5,6,7,8};
	System.out.println(findSecondSmallest(arr));
}
}
