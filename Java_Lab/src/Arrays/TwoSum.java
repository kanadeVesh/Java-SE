package Arrays;

public class TwoSum {
	public static int[] twoSum(int arr[]) {
		int sum=9;
		int arr1[]=new int[2];
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]+arr[i+1]==sum) {
				arr1[0]=i;
				arr1[1]=i+1;
			}
			
		 }
		return arr1;
		
	}
   public static void main(String[] args) {
	int arr[]= {11,15,2,7};
	int a[]=twoSum(arr);
	for(int i=0;i<a.length;i++) {
		System.out.print(a[i]+" ");
	}
	}
   }

