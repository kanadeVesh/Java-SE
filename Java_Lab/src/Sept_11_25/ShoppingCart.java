package Sept_11_25;

public class ShoppingCart {
	public void addToCart(Product p,int qty){
        if(qty<=p.getQuantity()){
            p.setQuantity(p.getQuantity()-qty);
            System.out.println(qty+" Laptop(s) added to cart");
        }else{
            System.out.println("Insufficient stocks");
        }
    }
}
