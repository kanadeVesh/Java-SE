import java.util.Arrays;
class Sample 
{
	public static void main(String[] args) 
	{
		selectionSort();
	}
	public static void Q1(){
		int arr1[]={5,4,3,2,1};
		int arr2[]={1,2,3,4,5};
		int narr[]=new int[arr1.length];
		for(int i=0;i<arr1.length;i++){
					narr[i]=arr1[i]+arr2[i];
			}
			System.out.println(Arrays.toString(narr));
		}
		public static void Q2(){
		int arr1[]={5,4,3,2,1};
		int arr2[]={1,2,3,4,5};
		int narr[]=new int[arr1.length+arr2.length];
		int indx=0;
		for(int i=0;i<arr1.length;i++){
					narr[indx]=arr1[i];
					indx++;
			}
			for(int i=0;i<arr2.length;i++){
					narr[indx]=arr2[i];
					indx++;
			}
			
			System.out.println(Arrays.toString(narr));
		}
		
		public static void Q3(){
			int start=1;
			int end=100;
			
			for(int i=start;i<=end;i++){
				int num=i;
				boolean isPrime=true;
				if(num<=1) isPrime=false;
                else {
					for(int j=2;j<=num/2;j++){ 
						if(num%j==0){ 
					isPrime=false;
					break;
				}
			}
        }
		if(isPrime==true){
			System.out.print(i+" ");
		}
    }
}
	//febonachi 
	public static void Q4(){
		int a=0;
		int b=1;
		int n=5;
		int sum=0;
		
		for (int i=1;i<=n;i++)
		{
			System.out.print(a+" ");//0,1,1,2,3
			sum=a+b; //1,2,3,5
			a=b;//1,1,2,3
			b=sum;//1,2,3,5
		}
	}
	//automorphic number
	public static void Q5(int n){
		int temp=n;
		int sq=n*n;
		int digit=0;
		while(temp!=0){
			digit++;
			temp/=10;
		}
		
		int mod=1;
		for(int i=1;i<=digit;i++){
			mod*=10;
		}
		int l=0;
		l=sq%mod;
		if(n==l){
			System.out.println("Automorbhic");
		}
	}
	
	public static void spyNum(int n){
		int temp=n;
		int sum=0;
		int p=1;
		
		while(temp!=0){
		 	int r=temp%10;
			sum+=r;
			p*=r;
			temp/=10;
		}
		if(sum==p){
			System.out.println("Spy num");
		}else{
			System.out.println("Not A Spy num");
		}
	}
	

	
	public static void selectionSort(){
		int arr[] = {23,45,677,889,0,23,4,5,8,10};
		 for(int i = 0; i < arr.length; i++){
			int minIndex = i;
			for(int j = i+1; j < arr.length; j++){
				if(arr[j] < arr[minIndex]){
					minIndex = j;
				}
			}
							
				int temp = arr[i];
				arr[i] = arr[minIndex];
				arr[minIndex] = temp;
		}
		System.out.print(Arrays.toString(arr));
	}
}
