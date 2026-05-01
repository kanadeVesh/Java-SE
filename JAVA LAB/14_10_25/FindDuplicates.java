class FindDuplicates 
{
	public static void main(String[] args) 
	{
		int arr[]={101, 205, 101, 310, 101, 420, 605, 205, 518, 420};
		System.out.print("Duplicate Product IDs: ");
		detectDuplicates(arr);
	}
	
	public static void detectDuplicates(int arr[]){
		for(int i=0;i<arr.length;i++){
			int count=1;int found=0;
			for(int j=0;j<arr.length;j++){
				if(arr[i]==arr[j] && i<j){
					count++;
				}
				if(arr[i]==arr[j] && i>j){
					found=1;
					break;
				}
			}
			if(found==0 && count>1){
				System.out.print(arr[i]+" ");
			}
		}
}
}

