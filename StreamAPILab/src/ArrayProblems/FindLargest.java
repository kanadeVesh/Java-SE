package ArrayProblems;

import java.util.Arrays;
import java.util.Comparator;

public class FindLargest {
   public static void main(String[] args) {
	   int arr[]= {1,2,3,6,5,7,8,9,20,80};
	   int max=Arrays.stream(arr).max().getAsInt();
	   System.out.println(max);
	   
	   int sLargest=Arrays.stream(arr).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);
	   System.out.println(sLargest);
	   
	   System.out.println("maximum array sum is: "+(max+sLargest));
	   
   }
}
