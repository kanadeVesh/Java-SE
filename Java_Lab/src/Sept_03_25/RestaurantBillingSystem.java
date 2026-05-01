package Sept_03_25;
import java.util.Scanner;
public class RestaurantBillingSystem {
  static String restaurantName="Hotel Habibi";
  String customerName;
  String foodItem ;
  int orderQuantity;
  
  public void selectItems(String customerName,String foodItem,int orderQuantity) {
	  this.customerName=customerName;
	  this.foodItem=foodItem;
	  this.orderQuantity=orderQuantity;
  }
  public void order() {
	  int price=0;
	  int baseAmount=0;
	  double gst=0;
	  double discount=0;
	  if(this.foodItem.equals("pizza")) {
		  price=200;
	  }else if(this.foodItem.equals("Burger")) {
		  price=150;
	  }else if(this.foodItem.equals("pasta")) {
		  price=120;
	  }else if(this.foodItem.equals("sandwich")) {
		  price=100;
	  }else {
		  System.out.println("Enter valide input");
	  }
	  baseAmount=this.orderQuantity*price;
	  gst=0.05*baseAmount;
	  if(baseAmount>500) {
		  discount=0.10*baseAmount;
	  }else {
		  discount=0;
	  }
	  
	  double finalBill=gst+baseAmount-discount;
	  
	  System.out.println("-------------Bill Receipt--------------");
	  System.out.println("Restaurant name: "+restaurantName);
	  System.out.println("Customer name: "+this.customerName);
	  System.out.println("Food Item: "+this.foodItem);
	  System.out.println("Quantity: "+this.orderQuantity);
	  System.out.println("BaseAmount: "+baseAmount);
	  System.out.println("GST(5%):"+gst);
	  System.out.println("Discount(10%):"+discount);
	  System.out.println("FinalBill: "+finalBill);
	  System.out.println("---------------------------------------");

  }
  public static void main(String[] args) {
	  RestaurantBillingSystem r1=new RestaurantBillingSystem();
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter Customer Name");
	  String customerName=sc.nextLine();
	  System.out.println("Enter Food Item Name");
	  String foodItem= sc.nextLine();
	  System.out.println("Enter Order Quantity");
	  int orderQuantity=sc.nextInt();
	 r1.selectItems(customerName, foodItem, orderQuantity);
	 r1.order();
	 sc.close();
}
}
