package Arrays;
public class MissingIntInArr {
    public static void FindMissing(int arr[]) {
    	int k=1;
    	for(int i=0;i<arr.length;i++) {
    		if(arr[i]!=k) {
    			break;
    		}
    		k++;
    	}
    	System.out.println(k);
    }
    public static void main(String[] args) {
		int arr[]= {1,2,4,5,6};
		FindMissing(arr);
	}
}
