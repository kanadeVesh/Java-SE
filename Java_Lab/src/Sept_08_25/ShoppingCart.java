  package Sept_08_25;

public class ShoppingCart {
    private double itemPrice;
    private double quantity;
    private double discountPercentage;
    
    public void setItemPrice(double itemPrice) {
		this.itemPrice = itemPrice;
	}
    public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
    public void setDiscountPercentage(double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}
    public double getItemPrice() {
		return itemPrice;
	}
    public double getQuantity() {
		return quantity;
	}
    public double getDiscountPercentage() {
		return discountPercentage;
	}
    
    public double calculateTotalPrice() {
    	double totalPrice= this.itemPrice*this.quantity;
    	return totalPrice;
    }
    public double calculateDiscountedPrice() {
    	double discountedPrice=(this.itemPrice*this.quantity)-(this.itemPrice*this.quantity)*(this.discountPercentage/100);
    	return discountedPrice;
    }
}
