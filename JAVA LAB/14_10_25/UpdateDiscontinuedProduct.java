class UpdateDiscontinuedProduct
{
	public static void main(String[] args) 
	{
		int oldProductCode = 503;
        int newProductCode = 999;
		
		int arr[]={501, 502, 503, 504, 505, 502, 503};
		
		for(int i=0;i<arr.length;i++){
			if(arr[i]==oldProductCode){
				arr[i]=newProductCode;
			}
			
		}
		System.out.println("new Array");
			for(int j=0;j<arr.length;j++){
			System.out.print(arr[j]);
			}
	}
}
