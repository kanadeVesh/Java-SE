package ArrayProblems;

import java.util.Arrays;

public class RemoveDuplicates {
  public static void main(String[] args) {
	int arr[] = {1,2,3,3,4,5,6,7};
	
    int arr1[]=Arrays.stream(arr).distinct().toArray();
    System.out.println(Arrays.toString(arr1));
}
}
