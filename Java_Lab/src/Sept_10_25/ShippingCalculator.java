package Sept_10_25;
import java.util.Scanner;
public class ShippingCalculator {
	 public static void main(String []args){
	      Scanner sc=new Scanner(System.in);
	      Package p=new Package();
	    System.out.println("Enter shipping Distance:");
	    p.setShippingDistance(sc.nextInt());
	    System.out.println("Enter Package Weight:");
	    p.setpackageWeight(sc.nextDouble());
	    ShippingFee.calculateFee(p);
	    System.out.println("Shipping Fee: "+p.getFeeAmount());
	    sc.close();
	  }
}



