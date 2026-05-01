package Sept_08_25;
   import java.util.Scanner;
public class UserFlipKart {
   public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	ShoppingCart s1=new ShoppingCart();
	
	System.out.println("Enter Item Price:");
	double itemPrice=sc.nextDouble();
	System.out.println("Enter Item Quantity:");
	double quantity=sc.nextDouble();
	System.out.println("Enter DiscountPercentage:");
	double discountPercentage=sc.nextDouble();
	
	s1.setItemPrice(itemPrice);
	s1.setQuantity(quantity);
	s1.setDiscountPercentage(discountPercentage);
	System.out.println("TotalPrice: "+s1.calculateTotalPrice()+"\nDiscounted Price:"+s1.calculateDiscountedPrice());
	sc.close();
   }
}
