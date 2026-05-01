package Sept_09_25;
import java.util.Scanner;
public class UserSwiggy {
   public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	FoodItems f1=new FoodItems();
//	FoodItems f2=new FoodItems();
//	FoodItems f3=new FoodItems();
	
	System.out.println("Enter Item Name:");
	f1.setItemName(sc.nextLine());
	System.out.println("Enter Item Price:");
	f1.setPrice(sc.nextDouble());
	sc.nextLine();
	System.out.println("Enter Item CATAGORY:");
	f1.setCategory(sc.nextLine());
//	System.out.println("Item Name:"+f1.getItemName()+"\nItem Price:"+f1.getPrice()+"\nFood Category:"+f1.getCategory());
//	System.out.println("---------------------------------");
//	System.out.println("Item Name:"+f2.getItemName()+"\nItem Price:"+f2.getPrice()+"\nFood Category:"+f2.getCategory());
//	System.out.println("---------------------------------");
//	System.out.println("Item Name:"+f3.getItemName()+"\nItem Price:"+f3.getPrice()+"\nFood Category:"+f3.getCategory());
//	System.out.println("---------------------------------");
	
	System.out.println(f1.displayDetail());
//	System.out.println(f2.displayDetail());
//	System.out.println(f3.displayDetail());
	
	System.out.println("Update Price:y/n");
	char choice=sc.next().charAt(0);
	
	switch(choice) {
	case 'y':
		System.out.println("Enter updated Price:");
		double updatePrice=sc.nextDouble();
		f1.updatePrice(updatePrice);
		System.out.println("Price of "+f1.getItemName()+ " after Updation:");
		System.out.println(f1.getPrice());
		break;
	case 'n':
		System.out.println("Exit");
	}
	sc.close();
	
}    
}
