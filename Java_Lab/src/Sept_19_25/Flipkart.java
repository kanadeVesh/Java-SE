package Sept_19_25;

public class Flipkart {
    public static void main(String[] args) {
    	Order o=new Order("Asus",124000,5,"Ammerpet","Card");
    	Order o2=new Order(o,"Gareebpet","Cash");
    	System.out.println(o.displayOrder());
    	System.out.println(o2.displayOrder());
    }
}
