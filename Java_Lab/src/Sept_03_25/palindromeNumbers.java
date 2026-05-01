package Sept_03_25;
import java.util.Scanner;
public class palindromeNumbers {
     public void isPalindrome(int range) {
    	 for(int i=1;i<=range;i++) {
    		 int temp=i;
    		 int digit=0;
    		 int rev=0;
    		 while(temp!=0) {
    			digit=temp%10;
    			rev=(rev*10)+digit;
    			temp=temp/10;
    		 }
    		 if(rev==i) {
 				System.out.println(i);
 			}else {
 				temp=i;
 				digit=0;
 				rev=0;
 			}
    	 }
    	  
     }
     public static void main(String []args) {
		  Scanner sc=new Scanner(System.in);
		  palindromeNumbers p1=new palindromeNumbers();
		  System.out.println("Enter the Range");
		  int range=sc.nextInt();
		  p1.isPalindrome(range);
		  sc.close();
	  }
}
