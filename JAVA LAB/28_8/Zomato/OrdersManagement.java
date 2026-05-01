/*
1. Zomato (Food Delivery App)

Scenario: Zomato wants to track how many total orders are placed across the entire 
app. Each restaurant can only record its last order (since we aren’t using arrays).
Create a class Restaurant with:
An instance variable restaurantName.
An instance variable lastOrderedItem.
A static variable totalOrders.
A method placeOrder(String itemName, int quantity) that sets lastOrderedItem and 
increases totalOrders.
Question: Show how ordering food from different restaurants updates totalOrders.
*/

class OrdersManagement{
String restaurantName;
String lastOrderItem;
static int totalOrders;

   public void placeOrder(String restaurantName,String itemName,int quantity){
	   this.restaurantName=restaurantName;
	   this.lastOrderItem=itemName;
	   totalOrders=quantity+totalOrders;
	   System.out.println("Restaurant:"+restaurantName);
	   System.out.println("Last Order:"+ lastOrderItem);
	   System.out.println("Total orders:"+ totalOrders);
   }
}