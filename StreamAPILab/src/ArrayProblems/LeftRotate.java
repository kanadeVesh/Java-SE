package ArrayProblems;

import java.util.Arrays;
import java.util.stream.IntStream;

public class LeftRotate {
public static void main(String[] args) {
	int arr[]= {1,2,3,4,5};
	
	int newArray[]=IntStream.range(0, arr.length)
			                    .map(i->arr[(i+1)%arr.length]).toArray();
	System.out.println(Arrays.toString(newArray));
}
}
