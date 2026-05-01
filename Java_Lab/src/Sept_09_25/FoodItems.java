package Sept_09_25;

public class FoodItems {
 private String itemName;
 private double price;
 private String category;
 
 public void setItemName(String itemName) {
	if(itemName.equals("null") || itemName.equals("")) {
		System.out.println("invalide input");
		System.exit(0);;
	}else {
		this.itemName = itemName;
	}
}
 public void setPrice(double price) {
	
	if(price>0) {
		this.price = price;;
	}else {
		System.out.println("invalide input");
		System.exit(0);;
	}
}
 public void setCategory(String category) {
	this.category = category;
}
 
 public String getItemName() {
	return itemName;
}
 public double getPrice() {
	return price;
}
 public String getCategory() {
	return category;
}
 
 public void updatePrice(double price) {
	 this.price=price;
 }
 
 public String displayDetail() {
	 return "itemName"+itemName+
			"\nPrice:"+price+
			"\nCategory:"+ category;
			
 }
}
