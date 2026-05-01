package Sept_19_25;

public class Order {
    private String itemName;
    private double itemPrice;
    private int quantity;
    private String deliveryAddress;
    private String paymentMethod;
    
    Order(String itemName,double itemPrice,int quantity,String deliveryAddress,String paymentMethod){
    	this.itemName=itemName;
    	this.itemPrice=itemPrice;
    	this.quantity=quantity;
    	this.deliveryAddress=deliveryAddress;
    	this.paymentMethod=paymentMethod;
    }
    Order(Order o,String deliveryAddress,String paymentMethod){
    	this.itemName=o.itemName;
    this.itemPrice=	o.itemPrice;
    	this.quantity=o.quantity;
    	this.deliveryAddress=deliveryAddress;
    	this.paymentMethod=paymentMethod;
    }
    
    public String displayOrder() {
    	return "ItemName:"+itemName+
    			"\nItemPrice:"+itemPrice+
    			"\nItemQuantity:"+quantity+
    			"\nAddress:"+deliveryAddress+
    			"\npaymentMethod"+paymentMethod+
    			"\n\n";
    			
    			
    }
}
