package com.nit.arrayPrograms;

import java.util.Arrays;

public class LargestNumber {
public static void main(String[] args) {
	int arr[]= {1,2,6,5,3};
	int largest=Integer.MIN_VALUE;
	int smallest=Integer.MAX_VALUE;
	
	for(int i=0;i<arr.length;i++) {
		if(arr[i]>largest) {
			largest=arr[i];
		}
		if(arr[i]<smallest) {
			smallest=arr[i];
		}
	}
	System.out.println("largest number is :"+largest);
	System.out.println("smallest number is :"+smallest);
	
	
}
}
