package Sept_11_25;
import java.util.Scanner;
public class OnlineShoppingApp {
	public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Product p=new Product();
        String name=sc.next();
        p.setName(name);
        double price=sc.nextDouble();
        p.setPrice(price);
        int quantity=sc.nextInt();
        p.setQuantity(quantity);
        ShoppingCart s=new ShoppingCart();
        int qty=sc.nextInt();
        s.addToCart(p,qty);
        System.out.println(p.displayProduct());
        sc.close();
    }
}
