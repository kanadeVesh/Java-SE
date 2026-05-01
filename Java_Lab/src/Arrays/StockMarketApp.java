package Arrays;

public class StockMarketApp {
	public static void detectPriceDrops(double price[]){
        double dropPercentage=0;
       
        for(int i=1;i<price.length;i++){
            double prev=price[i-1];
            double current=price[i];
            dropPercentage=((prev-current)/prev)*100;
            if(dropPercentage>5){
                System.out.print("Day "+i+": drop > 5%, ");
            }
        }
    }
    public static void main(String[] args){
        double price[]={100.0, 98.0, 92.0, 95.0, 89.0};
        detectPriceDrops(price);
    }
}
