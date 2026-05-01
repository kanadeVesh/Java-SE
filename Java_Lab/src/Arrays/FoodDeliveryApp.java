package Arrays;

public class FoodDeliveryApp {
	public static void updateOrderQueue(int currOrder[],int newOrder){
        for(int i=1;i<currOrder.length;i++){
            currOrder[i-1]=currOrder[i];
        }
        currOrder[currOrder.length-1]=newOrder;
        for(int i=0;i<currOrder.length;i++){
            System.out.print(currOrder[i]+" ");
        }
    }
    public static void main(String[] args){
        int arr[]={101, 102, 103, 104};
        updateOrderQueue(arr,105);
    }
}
