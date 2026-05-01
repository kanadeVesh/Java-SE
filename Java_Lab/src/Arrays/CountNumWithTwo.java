package Arrays;

public class CountNumWithTwo {
    public static void Count(int arr[]) {
    	int count=0;
    	for(int i=0;i<=arr.length-1;i++) {
    	    int temp=arr[i];
    	    while(temp!=0) {
    	    	  int digit=temp%10;
    	    	  if(digit==2) {
    	    		  count++;
    	    		  System.out.print(arr[i]+" ");
    	    		  
    	    		  break;
    	    	  }
    	    	  temp=temp/10;
    	    }
    	    
    		
    	}
    	System.out.println();
    	System.out.println(count);
    }
    public static void main(String[] args) {
		int arr[]= {1,12,32,44,222,102,34,56,67,125};
		Count(arr);
	}
}
