import java.util.Arrays;
class MergeSort 
{
	public static void main(String[] args) 
	{
		int arr1[]={120, 250, 375};
		int arr2[]={200, 340, 400};
		int newArr[]=new int[arr1.length+arr2.length];
		int index=0;
		for(int i=0;i<arr1.length;i++){
			newArr[index]=arr1[i];
			index++;
		}
		for(int i=0;i<arr2.length;i++){
			newArr[index]=arr2[i];
			index++;
		}
		
		System.out.println(Arrays.toString(newArr));
		
	}
}
