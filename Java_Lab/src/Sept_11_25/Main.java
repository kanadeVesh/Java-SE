package Sept_11_25;
import java.util.Scanner;
public class Main {
	public static void main(String[] args){
	    Scanner sc=new Scanner(System.in);
	    Order o=new Order();
	     int orderId=sc.nextInt();
	    o.setOrderId(orderId);
	    String foodItem=sc.next();
	    o.setFoodItem(foodItem);
	    double price=sc.nextDouble();
	    o.setPrice(price);
	    boolean delivered=sc.nextBoolean();
	    o.setDelivered(delivered);
	   
	     System.out.println(o.displayOrder());
	    o.markAsDelivered();
	    sc.close();
	  }
}
