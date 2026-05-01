package Sept_11_25;

public class DeliveryService {
	 public static int processOrder(Order o){
	        int dCharge=0;
	        if(o.getPrice()>0){
	        dCharge=50;
	        }else{
	            dCharge=0;
	        }
	        return dCharge;
	    }
}
