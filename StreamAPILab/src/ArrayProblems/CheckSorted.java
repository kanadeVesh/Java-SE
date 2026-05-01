package ArrayProblems;

import java.util.stream.IntStream;

public class CheckSorted {
   public static void main(String[] args) {
	int arr[]= {1,2,3,3,3,4,5,6,7,8,9,10};
	
	boolean result=IntStream.range(0, arr.length-1).
			                 allMatch(i->arr[i]<=arr[i+1]);
	System.out.println(result);
}
}
