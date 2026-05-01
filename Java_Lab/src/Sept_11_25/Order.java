package Sept_11_25;

public class Order {
	private int orderId;
	    private String foodItem;
	    private double price;
	    private boolean delivered;
	
	   public void setOrderId(int orderId){
	      this.orderId=orderId;
	   }
	   public void setFoodItem(String foodItem){
	    this.foodItem=foodItem;
	   }
	   public void setDelivered(boolean delivered){
	        this.delivered=delivered;
	       }
	   public void setPrice(double price){
	       if(price>0){
	        this.price=price;
	       }else{
	        System.out.println("Invalid Input:");
	        System.exit(0);
	       }
	       
	   }
	   public int getOrderId(){
	       return orderId;
	   }
	   public String getFoodOrder(){
	    return foodItem;
	   }
	   public double getPrice(){
	    return price;
	   }
	   public boolean getDelivered(){
	    return delivered;
	   }
	
	   public String displayOrder(){
	    return "Processing Order " + orderId + " for " + foodItem +
	           "\nDelivery charge of  " + DeliveryService.processOrder(this) +
	           " applied"+
	           "\nOrder ID: "+orderId+", "+"Item: "+foodItem+", "+"Price: "+price+
	           ", Delivered: "+delivered;
	
	   }
	
	   public void markAsDelivered(){
	    delivered=true;
	    System.out.println("Order marked as Delivered");
	   }
}

