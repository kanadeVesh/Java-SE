package com.nit.arrayPrograms;

public class LinearSearch {
    public static void main(String[] args) {
		int []arr= {2,4,6,8,8,8,8,8,10,12,14,16};
		int key =8;
		for(int i=arr.length-1;i>=0;i--) {
			if(arr[i]==key) {
				System.out.println("Key found at index: "+i);
				System.exit(0);
			}
		}
	}
}
