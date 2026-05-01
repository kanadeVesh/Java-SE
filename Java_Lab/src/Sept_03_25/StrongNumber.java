package Sept_03_25;
import java.util.Scanner;
public class StrongNumber {
     public void isStrongNumber(int num){
    	int temp=num;
    	int sum=0;
    	int digit=0;
    	while(temp!=0) {
    		digit=temp%10;
    		int factorial=1;
    		for(int i=1;i<=digit;i++) {
    			factorial=factorial*i;
    		}
    		sum+=factorial;
    		temp=temp/10;
    	}
    	if(sum==num) {
    		System.out.println(num+" is a strong number.");
    	}else {
    		System.out.println(num+" is not a strong number.");
    	}
     }
     
     public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		StrongNumber s1=new StrongNumber();
		System.out.println("Enter a number");
		int num=sc.nextInt();
		s1.isStrongNumber(num);
		sc.close();
	}
}
