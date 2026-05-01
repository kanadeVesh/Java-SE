package Zepto;

public class MAin {
     public static void main(String[] args) {
    	 Order o=new Order("ZP4567","Shreyash",25);
    	 o.displaydetail();
    	 o.trackOrder();
    	 o.trackOrder(10);
     }
}
