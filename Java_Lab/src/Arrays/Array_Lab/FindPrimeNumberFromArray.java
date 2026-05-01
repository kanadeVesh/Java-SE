package Arrays.Array_Lab;
import java.util.Scanner;
public class FindPrimeNumberFromArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n");
		int n=sc.nextInt();
		if(n<0) {
			System.out.println("Error...Negative size");
			System.exit(n);
		}else if(n==0) {
			System.out.println("Error...Array size is 0");
			System.exit(n);
		}
		int arr[]=new int[n];
		System.out.println("Enter elements in Array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		findPrime(arr);
	}
	public static void findPrime(int arr[]) {
		 for (int i = 0; i < arr.length; i++) {
	            int currentNumber = arr[i];
	            boolean isPrime = true;
	            // A prime number must be greater than 1
	            if (currentNumber <= 1) {
	                isPrime = false;
	            } else {
	                for (int j = 2; j <= currentNumber / 2; j++) {
	                    // If the number is divisible by any 'j', it's not prime
	                    if (currentNumber % j == 0) {
	                        isPrime = false;
	                        break; // Exit the inner loop since we found a divisor
	                    }
	                }
	            }
	            if (isPrime) {
	                System.out.print(currentNumber + " ");
	            }
		 }
	}
}
