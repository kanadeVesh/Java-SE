package Arrays.Array_Lab;

public class FindMinMaxOfArray {
  public static void findMinMax(int arr[]) {
	  int min=arr[0];
	  int max=arr[0];
	  for(int i=1;i<arr.length;i++) {
		  for(int j=1;j<=arr.length-i;j++) {
			  if(arr[j]<min) {
				  min=arr[j];
			  }else if(arr[j]>max) {
				  max=arr[j];
			  }
		  }
	  }
	  System.out.println("Min:"+min+","+"Max:"+max);
  }
  public static void main(String[] args) {
	int arr[]= {10,5,6,1,20};
	findMinMax(arr);
}
}
