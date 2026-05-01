package com.nit.arrayPrograms;

import java.util.Arrays;

public class ReverseArray {
public static void main(String[] args) {
	int arr[]= {2,4,6,8,10,12,14,16};
	
	int first=0,last=arr.length-1;
	
	while(first<last) {
		int temp=arr[last];
		arr[last]=arr[first];
		arr[first]=temp;

         first++;
         last--;
	}
	System.out.println(Arrays.toString(arr));
}
}
