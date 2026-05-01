class  FindFrequency 
{
	public static void main(String[] args) 
	{
		int arr[]={101, 102, 101, 103, 104, 102, 101, 104, 104};
		findFrequency(arr);
	}
	
	public static void findFrequency(int arr[]){
		for(int i=0;i<arr.length;i++){
			int c=1; int found=0;
			for(int j=0;j<arr.length;j++){
				if(arr[i]==arr[j] && i<j){
					c++;
				}
				if(arr[i]==arr[j] && i>j){
					found=1;
					break;
				}
			}
			if(found==0 && c>=1){
				System.out.println(arr[i]+"-->"+c);
			}
			
		}
	}
}
