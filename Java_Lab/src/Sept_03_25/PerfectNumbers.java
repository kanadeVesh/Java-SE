package Sept_03_25;
import java.util.Scanner;
public class PerfectNumbers {
    public void isPerfectNumber(int range) {
    
    	for(int i=1;i<=range;i++) {
    		int sum=0;
    		for(int counter=1;counter<=i/2;counter++) {
    			if(i%counter==0) {
    				sum+=counter;
    			}
    		}
    		if(sum==i) {
    			System.out.println(i);
    		}
    	}
    	
    	 
   }
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		PerfectNumbers p1=new PerfectNumbers();
		System.out.println("enter the range");
		int range=sc.nextInt();
		p1.isPerfectNumber(range);
		sc.close();
		
	}
}
