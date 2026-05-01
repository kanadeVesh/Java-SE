package Sept_11_25;

public class Product {
	private String name;
    private double price;
    private int quantity;
    
    public void setName(String name){
        this.name=name;
    }
    public void setPrice(double price){
        if(price>0){
            this.price=price;
        }
        else{
            this.price=0;
        }

    }
    public void setQuantity(int quantity){
       if(quantity>0){
        this.quantity=quantity;
       }else{
        this.quantity=0;
       }
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }
    public String displayProduct(){
        return "Product: "+name+
               ", Price: "+price+
               ", Stock left: "+quantity;
    }
}
