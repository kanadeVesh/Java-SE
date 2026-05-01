/*
3. Recursive Sum Function
A recursive function sumOfN(n) calculates the sum of numbers from 1 to n.
If you mistakenly use a static variable sum inside the function, what will happen if you call sumOfN(5) and then sumOfN(3) afterward?
Why is a local variable the correct choice here?
*/
class RecursiveSumFunction{
	 public static void sumOfN(int n){
		 int sum=0;
		 for(int i=1;i<=n;i++){
			 sum+=i;
		 }
		 System.out.println("Sum of numbers from 1 to n is: "+sum);
	 }
	 
	 public static void main(String []args){
		 sumOfN(5); //1+2+3+4+5=15
		 sumOfN(3); //1+2+3=6
	 }
}