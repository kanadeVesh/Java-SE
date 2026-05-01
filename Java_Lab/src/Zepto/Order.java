package Zepto;

public class Order {
	private String orderId;
	private String customerName;
	private int deliveryTimeInMinutes;
	
	Order(String orderId,String customerName,int deliveryTimeInMinutes){
		this.orderId=orderId;
		this.customerName=customerName;
		this.deliveryTimeInMinutes=deliveryTimeInMinutes;
	}
	
	public void trackOrder() {
		if(deliveryTimeInMinutes>=0 && deliveryTimeInMinutes<=30) {
			if(deliveryTimeInMinutes>15) {
				System.out.println("Status:Preparing");
			}else if(deliveryTimeInMinutes>5 && deliveryTimeInMinutes<=10) {
				System.out.println("Status:Out for Delivery");
			}
		}else {
			System.out.println("Status:Delivered");
		}
	}
	public void trackOrder(int currTime) {
		System.out.println("ETA:"+(deliveryTimeInMinutes-currTime));
	}
	public void displaydetail() {
		System.out.println("Customer Name:"+customerName+"\nOrder ID:"+orderId);
				
	}
}
