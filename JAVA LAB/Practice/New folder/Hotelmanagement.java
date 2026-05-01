/*
A restaurant owner in Ameerpet want to develop an application for the restaurant
named as Mehfil.
The requirement is as follows:
   - Waiter will take orders from the customers from separate tables.
   - There must be an automated sytem due to which the Total Bill will be
     calculated and sent as a message to the customers mobile no.
  As a developer you have to design an application to fulfill the above
  requirements.

Output:
Dish name: Biryani
Quantity: 2.0
Price excluding GST: Rs. 2000.0
Food prepared. Enjoy your meal
Hello 9438123456 Hope you liked the food
Your bill has been prepared. Kindly pay Rs. 2370.0
*/
class Restaurant{
public static void placeOrder(String itemName,double quantity,double price,
                                long mobileNo){
System.out.println("Dish name: "+itemName);
System.out.println("Quantity: "+quantity);
double billExcludingGST = quantity*price;
System.out.println("Price excluding GST: Rs. "+billExcludingGST);
System.out.println("Food prepared. Enjoy your meal");
generateBill(mobileNo,billExcludingGST);//calling method by passing variables
}
public static void generateBill(long mobileNo,double billExcludingGST){
double gst = 18.5;
double amount =  ((gst/100.0)*billExcludingGST) + billExcludingGST;
sendMessage(mobileNo,amount);
}
public static void sendMessage(long mobileNo,double amount){
    System.out.println("Hello "+mobileNo+" Hope you liked the food");
System.out.println("Your bill has been prepared. Kindly pay Rs. "+amount);
}
public static void main(String []args){
placeOrder("Biryani",2,1000,9438123456L);
}
}