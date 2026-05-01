package com.nit.arrayPrograms;

public class SecondLargest {
public static void main(String[] args) {
	int arr[]= {1,2,6,5,3};
	int largest=Integer.MIN_VALUE;
	int smallest=Integer.MAX_VALUE;
	int secondLargest=Integer.MIN_VALUE;
	int secondSmallest=Integer.MAX_VALUE;
	
	
	for(int i=0;i<arr.length;i++) {
		if(arr[i]>largest) {
			largest=arr[i];
		}else if(arr[i]>secondLargest && largest!=arr[i]) {
			secondLargest=arr[i];
		}
	}
	System.out.println("Second Largest:"+secondLargest);
}
}
