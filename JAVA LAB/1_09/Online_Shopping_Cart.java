import java.util.Scanner;
public class Online_Shopping_Cart{
    import java.util.Scanner;
class Online_Shopping_Cart{
    double totalPrice;
    double item1	
    double item2;
    double item3;

    public void addItems(){
       Scanner sc=new Scanner(System.in);
       item1=sc.nextDouble();
       item2=sc.nextDouble();
       item3=sc.nextDouble();
       this.totalPrice=item1+item2+item3;

       System.out.println("Customer 1 Bill:");
       System.out.println("Total amount to pay: "+this.totalPrice);
    }
    public static void main(String[] args){
        Online_Shopping_Cart ob=new Online_Shopping_Cart();
        ob.addItems();
    }
}
}
