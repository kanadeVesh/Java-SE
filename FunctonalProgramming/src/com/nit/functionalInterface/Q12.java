package com.nit.functionalInterface;

import java.util.function.Function;
public class Q12 {
	public static void main(String[] args) {
		int[] arr= {1,2,3,4};
		
		Function<int [],Integer> f=(a)->a.length;
		System.out.println("Length of array is:"+f.apply(arr));
	}

}
