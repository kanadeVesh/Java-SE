class FindKthHighest 
{
	public static void main(String[] args) 
	{
		int arr[]={1,1,1,1,1,1,1,1,1,1,1,1,1,1,1};
		int k=3;
		int count=0;
		boolean isFound=false;
		for(int i=arr.length-1;i>0;i--){
			if(arr[i]>arr[i-1] && arr[i]!=arr[i-1]){
			count++;
			}
			if(count==k){
			System.out.println(k+" highest price: "+arr[i]);
			isFound=true;
			break;
		}
		}
		if(isFound==false){
			System.out.println("Not Found");
		}
		
	}
}
